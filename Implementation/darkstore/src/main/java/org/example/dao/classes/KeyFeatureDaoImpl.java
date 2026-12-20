package org.example.dao.classes;

import org.example.dao.interfaces.KeyFeatureDao;
import org.example.exception.InSufficientStockException;
import org.example.exception.InvalidCouponException;
import org.example.util.DBConnectionUtil;

import java.sql.*;
import java.time.LocalDate;
import java.util.Map;

public class KeyFeatureDaoImpl implements KeyFeatureDao {

    @Override
    public int placeOrderWithCart(int customerId, int darkStoreId, String deliveryAddress,
                                  Map<Integer, Integer> cart, String couponCode)
            throws InSufficientStockException, InvalidCouponException, SQLException {

        Connection con = DBConnectionUtil.getConnection();
        boolean originalAutoCommit = con.getAutoCommit();

        String stockSql = "SELECT COALESCE(SUM(quantityavailable), 0) AS total_stock FROM stockbatch WHERE productid = ? AND darkstoreid = ? AND expirydate >= CURDATE() AND quantityavailable > 0";
        String priceSql = "SELECT price FROM product WHERE id = ?";
        String couponSql = "SELECT id, validity, discount, discounttype, minamount FROM coupon WHERE code = ?";
        String insertOrderSql = "INSERT INTO orders (customerid, darkstoreid, riderid, couponid, deliveryaddress, subtotal, discountamount, totalamount, status, ordered_at, delivered_at) VALUES (?, ?, NULL, ?, ?, ?, ?, ?, 'placed', NOW(), NULL)";
        String batchSql = "SELECT id, quantityavailable FROM stockbatch WHERE productid = ? AND darkstoreid = ? AND expirydate >= CURDATE() AND quantityavailable > 0 ORDER BY expirydate ASC";
        String updateBatchSql = "UPDATE stockbatch SET quantityavailable = quantityavailable - ? WHERE id = ?";
        String insertItemSql = "INSERT INTO orderitem (orderid, productid, stockbatchid, quantity, unitprice, subtotal) VALUES (?, ?, ?, ?, ?, ?)";

        try {
            con.setAutoCommit(false);

            // 1. Check valid stock (BR1 & BR2) and calculate subtotal
            double subtotal = 0.0;
            for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {
                int productId = entry.getKey();
                int qty = entry.getValue();

                if (qty <= 0) {
                    throw new InSufficientStockException("Quantity must be greater than 0 for product ID " + productId);
                }

                try (PreparedStatement ps = con.prepareStatement(stockSql)) {
                    ps.setInt(1, productId);
                    ps.setInt(2, darkStoreId);
                    ResultSet rs = ps.executeQuery();
                    if (rs.next()) {
                        int available = rs.getInt("total_stock");
                        if (available < qty) {
                            throw new InSufficientStockException(
                                    "Insufficient non-expired stock for Product ID " + productId +
                                            " (requested: " + qty + ", available: " + available + ")"
                            );
                        }
                    }
                }

                try (PreparedStatement ps = con.prepareStatement(priceSql)) {
                    ps.setInt(1, productId);
                    ResultSet rs = ps.executeQuery();
                    if (!rs.next()) {
                        throw new InSufficientStockException("Product ID " + productId + " not found.");
                    }
                    subtotal += rs.getDouble("price") * qty;
                }
            }

            // 2. Validate optional coupon (BR4)
            Integer couponId = null;
            double discountAmount = 0.0;

            if (couponCode != null && !couponCode.trim().isEmpty()) {
                try (PreparedStatement ps = con.prepareStatement(couponSql)) {
                    ps.setString(1, couponCode.trim().toLowerCase());
                    ResultSet rs = ps.executeQuery();
                    if (!rs.next()) {
                        throw new InvalidCouponException("Coupon '" + couponCode + "' does not exist.");
                    }

                    LocalDate validity = rs.getDate("validity").toLocalDate();
                    double minAmount = rs.getDouble("minamount");
                    double discount = rs.getDouble("discount");
                    String type = rs.getString("discounttype");

                    if (validity.isBefore(LocalDate.now())) {
                        throw new InvalidCouponException("Coupon '" + couponCode + "' expired on " + validity);
                    }
                    if (subtotal < minAmount) {
                        throw new InvalidCouponException(
                                "Cart subtotal (" + subtotal + ") is below minimum (" + minAmount + ") for coupon '" + couponCode + "'"
                        );
                    }

                    couponId = rs.getInt("id");
                    discountAmount = "percent".equalsIgnoreCase(type)
                            ? subtotal * (discount / 100.0)
                            : discount;
                    if (discountAmount > subtotal) {
                        discountAmount = subtotal;
                    }
                }
            }

            double totalAmount = subtotal - discountAmount;

            // 3. Insert order
            int orderId;
            try (PreparedStatement ps = con.prepareStatement(insertOrderSql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, customerId);
                ps.setInt(2, darkStoreId);
                if (couponId != null) {
                    ps.setInt(3, couponId);
                } else {
                    ps.setNull(3, Types.INTEGER);
                }
                ps.setString(4, deliveryAddress);
                ps.setDouble(5, subtotal);
                ps.setDouble(6, discountAmount);
                ps.setDouble(7, totalAmount);
                ps.executeUpdate();

                ResultSet keys = ps.getGeneratedKeys();
                keys.next();
                orderId = keys.getInt(1);
            }

            // 4. Deduct stock from earliest-expiry batches first (FEFO) & insert orderitem
            for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {
                int productId = entry.getKey();
                int remaining = entry.getValue();

                double unitPrice = 0.0;
                try (PreparedStatement ps = con.prepareStatement(priceSql)) {
                    ps.setInt(1, productId);
                    ResultSet rs = ps.executeQuery();
                    if (rs.next()) {
                        unitPrice = rs.getDouble("price");
                    }
                }

                try (PreparedStatement ps = con.prepareStatement(batchSql)) {
                    ps.setInt(1, productId);
                    ps.setInt(2, darkStoreId);
                    ResultSet rs = ps.executeQuery();

                    while (rs.next() && remaining > 0) {
                        int batchId = rs.getInt("id");
                        int take = Math.min(remaining, rs.getInt("quantityavailable"));

                        try (PreparedStatement updateBatch = con.prepareStatement(updateBatchSql)) {
                            updateBatch.setInt(1, take);
                            updateBatch.setInt(2, batchId);
                            updateBatch.executeUpdate();
                        }

                        try (PreparedStatement insertItem = con.prepareStatement(insertItemSql)) {
                            insertItem.setInt(1, orderId);
                            insertItem.setInt(2, productId);
                            insertItem.setInt(3, batchId);
                            insertItem.setInt(4, take);
                            insertItem.setDouble(5, unitPrice);
                            insertItem.setDouble(6, take * unitPrice);
                            insertItem.executeUpdate();
                        }

                        remaining -= take;
                    }
                }
            }

            con.commit();
            return orderId;

        } catch (Exception e) {
            con.rollback();
            throw e;
        } finally {
            con.setAutoCommit(originalAutoCommit);
        }
    }

    @Override
    public String updateOrderStatus(int orderId, String newStatus, Integer riderId) throws SQLException {
        Connection con = DBConnectionUtil.getConnection();
        boolean originalAutoCommit = con.getAutoCommit();
        String status = newStatus.trim().toLowerCase();

        String packOrderSql = "UPDATE orders SET status = 'packed' WHERE id = ? AND status = 'placed'";
        String dispatchOrderSql = "UPDATE orders SET riderid = ?, status = 'out_for_delivery' WHERE id = ? AND status = 'packed'";
        String setRiderBusySql = "UPDATE rider SET status = 'busy' WHERE id = ? AND status = 'available'";
        String findRiderSql = "SELECT riderid FROM orders WHERE id = ? AND status = 'out_for_delivery'";
        String markDeliveredSql = "UPDATE orders SET status = 'delivered', delivered_at = NOW() WHERE id = ?";
        String setRiderAvailableSql = "UPDATE rider SET status = 'available' WHERE id = ?";

        try {
            con.setAutoCommit(false);

            if ("packed".equals(status)) {
                try (PreparedStatement ps = con.prepareStatement(packOrderSql)) {
                    ps.setInt(1, orderId);
                    if (ps.executeUpdate() != 1) {
                        con.rollback();
                        return "Order must be in 'placed' status to mark as packed.";
                    }
                }
                con.commit();
                return "Order " + orderId + " marked as PACKED.";

            } else if ("out_for_delivery".equals(status)) {
                if (riderId == null || riderId <= 0) {
                    con.rollback();
                    return "A valid Rider ID is required for 'out_for_delivery'.";
                }

                try (PreparedStatement ps = con.prepareStatement(dispatchOrderSql)) {
                    ps.setInt(1, riderId);
                    ps.setInt(2, orderId);
                    if (ps.executeUpdate() != 1) {
                        con.rollback();
                        return "Order must be in 'packed' status before assigning a rider.";
                    }
                }

                try (PreparedStatement ps = con.prepareStatement(setRiderBusySql)) {
                    ps.setInt(1, riderId);
                    if (ps.executeUpdate() != 1) {
                        con.rollback();
                        return "Rider " + riderId + " is not available.";
                    }
                }

                con.commit();
                return "Rider " + riderId + " assigned. Order " + orderId + " is OUT_FOR_DELIVERY.";

            } else if ("delivered".equals(status)) {
                Integer assignedRiderId = null;
                try (PreparedStatement ps = con.prepareStatement(findRiderSql)) {
                    ps.setInt(1, orderId);
                    ResultSet rs = ps.executeQuery();
                    if (!rs.next()) {
                        con.rollback();
                        return "Order must be in 'out_for_delivery' status to mark as delivered.";
                    }
                    int r = rs.getInt("riderid");
                    assignedRiderId = rs.wasNull() ? null : r;
                }

                try (PreparedStatement ps = con.prepareStatement(markDeliveredSql)) {
                    ps.setInt(1, orderId);
                    ps.executeUpdate();
                }

                if (assignedRiderId != null) {
                    try (PreparedStatement ps = con.prepareStatement(setRiderAvailableSql)) {
                        ps.setInt(1, assignedRiderId);
                        ps.executeUpdate();
                    }
                }

                con.commit();
                return "Order " + orderId + " marked as DELIVERED.";
            }

            con.rollback();
            return "Invalid status. Allowed: packed, out_for_delivery, delivered.";

        } catch (SQLException e) {
            con.rollback();
            throw e;
        } finally {
            con.setAutoCommit(originalAutoCommit);
        }
    }

    @Override
    public String cancelOrderAndRestoreStock(int orderId) throws SQLException {
        Connection con = DBConnectionUtil.getConnection();
        boolean originalAutoCommit = con.getAutoCommit();

        String selectOrderSql = "SELECT status, riderid FROM orders WHERE id = ?";
        String selectItemsSql = "SELECT stockbatchid, quantity FROM orderitem WHERE orderid = ?";
        String restoreBatchSql = "UPDATE stockbatch SET quantityavailable = quantityavailable + ? WHERE id = ?";
        String cancelOrderSql = "UPDATE orders SET status = 'cancelled' WHERE id = ?";
        String setRiderAvailableSql = "UPDATE rider SET status = 'available' WHERE id = ?";

        try {
            con.setAutoCommit(false);

            Integer riderId = null;
            try (PreparedStatement ps = con.prepareStatement(selectOrderSql)) {
                ps.setInt(1, orderId);
                ResultSet rs = ps.executeQuery();
                if (!rs.next()) {
                    con.rollback();
                    return "Order " + orderId + " not found.";
                }
                String currentStatus = rs.getString("status");
                if ("delivered".equalsIgnoreCase(currentStatus) || "cancelled".equalsIgnoreCase(currentStatus)) {
                    con.rollback();
                    return "Cannot cancel an order that is already " + currentStatus + ".";
                }
                int r = rs.getInt("riderid");
                riderId = rs.wasNull() ? null : r;
            }

            try (PreparedStatement ps = con.prepareStatement(selectItemsSql)) {
                ps.setInt(1, orderId);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    int batchId = rs.getInt("stockbatchid");
                    int qty = rs.getInt("quantity");
                    try (PreparedStatement updateBatch = con.prepareStatement(restoreBatchSql)) {
                        updateBatch.setInt(1, qty);
                        updateBatch.setInt(2, batchId);
                        updateBatch.executeUpdate();
                    }
                }
            }

            try (PreparedStatement ps = con.prepareStatement(cancelOrderSql)) {
                ps.setInt(1, orderId);
                ps.executeUpdate();
            }

            if (riderId != null) {
                try (PreparedStatement ps = con.prepareStatement(setRiderAvailableSql)) {
                    ps.setInt(1, riderId);
                    ps.executeUpdate();
                }
            }

            con.commit();
            return "Order " + orderId + " CANCELLED and stock restored successfully.";

        } catch (SQLException e) {
            con.rollback();
            throw e;
        } finally {
            con.setAutoCommit(originalAutoCommit);
        }
    }

    @Override
    public void printLowStockAndRestockReport(int threshold) throws SQLException {
        String lowStockSql = "SELECT ds.name AS store_name, p.id AS product_id, p.name AS product_name, COALESCE(SUM(CASE WHEN sb.expirydate >= CURDATE() THEN sb.quantityavailable ELSE 0 END), 0) AS valid_stock FROM darkstore ds CROSS JOIN product p LEFT JOIN stockbatch sb ON sb.darkstoreid = ds.id AND sb.productid = p.id GROUP BY ds.id, ds.name, p.id, p.name HAVING valid_stock < ? ORDER BY ds.name, valid_stock ASC";

        try (PreparedStatement ps = DBConnectionUtil.getConnection().prepareStatement(lowStockSql)) {
            ps.setInt(1, threshold);
            ResultSet rs = ps.executeQuery();
            System.out.println("\n--- Low-Stock Products & Restock Suggestions (Threshold < " + threshold + ") ---");
            while (rs.next()) {
                int validStock = rs.getInt("valid_stock");
                System.out.printf("Store: %-18s | Product: %-20s (ID %d) | Valid Stock: %d | Suggest Restock: %d%n",
                        rs.getString("store_name"),
                        rs.getString("product_name"),
                        rs.getInt("product_id"),
                        validStock,
                        (threshold * 2 - validStock));
            }
        }
    }

    @Override
    public void printExpiredAndBestSellingReports() throws SQLException {
        Connection con = DBConnectionUtil.getConnection();

        String expiredSql = "SELECT ds.name AS store_name, p.name AS product_name, sb.batchnumber, sb.quantityavailable, (sb.quantityavailable * p.price) AS expired_value, sb.expirydate FROM stockbatch sb JOIN darkstore ds ON sb.darkstoreid = ds.id JOIN product p ON sb.productid = p.id WHERE sb.expirydate < CURDATE() AND sb.quantityavailable > 0 ORDER BY sb.expirydate ASC";
        String bestSellerSql = "SELECT ds.name AS store_name, p.name AS product_name, SUM(oi.quantity) AS total_units_sold, SUM(oi.subtotal) AS total_revenue FROM orderitem oi JOIN orders o ON oi.orderid = o.id JOIN darkstore ds ON o.darkstoreid = ds.id JOIN product p ON oi.productid = p.id WHERE o.status <> 'cancelled' GROUP BY ds.id, ds.name, p.id, p.name ORDER BY ds.name, total_units_sold DESC";

        // R2: Expired stock value
        try (PreparedStatement ps = con.prepareStatement(expiredSql);
             ResultSet rs = ps.executeQuery()) {
            double grandTotal = 0.0;
            while (rs.next()) {
                double val = rs.getDouble("expired_value");
                grandTotal += val;
                System.out.printf("\nStore: %-18s | Product: %-18s | Batch: %-10s | Qty: %3d | Expiry: %s | Value: %.2f%n",
                        rs.getString("store_name"),
                        rs.getString("product_name"),
                        rs.getString("batchnumber"),
                        rs.getInt("quantityavailable"),
                        rs.getDate("expirydate"),
                        val);
            }
            System.out.printf("Total Expired Stock Value: %.2f%n", grandTotal);
        }

        // R3: Best-selling products per store
        try (PreparedStatement ps = con.prepareStatement(bestSellerSql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                System.out.printf("\nStore: %-18s | Product: %-20s | Units Sold: %4d | Revenue: %.2f%n",
                        rs.getString("store_name"),
                        rs.getString("product_name"),
                        rs.getInt("total_units_sold"),
                        rs.getDouble("total_revenue"));
            }
        }
    }
}