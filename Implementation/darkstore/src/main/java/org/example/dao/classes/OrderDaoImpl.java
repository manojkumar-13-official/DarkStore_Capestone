package org.example.dao.classes;

import org.example.dao.interfaces.OrderDao;
import org.example.entity.Orders;
import org.example.util.DBConnectionUtil;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class OrderDaoImpl implements OrderDao {

    @Override
    public Orders getOrderById(int orderId) {
        Orders order = null;

        try (Connection con = DBConnectionUtil.getConnection()) {
            String sql = "select * from orders where id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, orderId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int riderVal = rs.getInt("riderid");
                Integer riderId = rs.wasNull() ? null : riderVal;

                int couponVal = rs.getInt("couponid");
                Integer couponId = rs.wasNull() ? null : couponVal;

                Timestamp deliveredTs = rs.getTimestamp("delivered_at");
                LocalDateTime deliveredAt = (deliveredTs != null) ? deliveredTs.toLocalDateTime() : null;

                order = new Orders(
                        rs.getInt("id"),
                        rs.getInt("customerid"),
                        rs.getInt("darkstoreid"),
                        riderId,
                        couponId,
                        rs.getString("deliveryaddress"),
                        rs.getDouble("subtotal"),
                        rs.getDouble("discountamount"),
                        rs.getDouble("totalamount"),
                        rs.getString("status"),
                        rs.getTimestamp("ordered_at").toLocalDateTime(),
                        deliveredAt
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return order;
    }

    @Override
    public List<Orders> getAllOrders() {
        List<Orders> orders = new ArrayList<>();

        try (Connection con = DBConnectionUtil.getConnection()) {
            String sql = "select * from orders";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                int riderVal = rs.getInt("riderid");
                Integer riderId = rs.wasNull() ? null : riderVal;

                int couponVal = rs.getInt("couponid");
                Integer couponId = rs.wasNull() ? null : couponVal;

                Timestamp deliveredTs = rs.getTimestamp("delivered_at");
                LocalDateTime deliveredAt = (deliveredTs != null) ? deliveredTs.toLocalDateTime() : null;

                Orders order = new Orders(
                        rs.getInt("id"),
                        rs.getInt("customerid"),
                        rs.getInt("darkstoreid"),
                        riderId,
                        couponId,
                        rs.getString("deliveryaddress"),
                        rs.getDouble("subtotal"),
                        rs.getDouble("discountamount"),
                        rs.getDouble("totalamount"),
                        rs.getString("status"),
                        rs.getTimestamp("ordered_at").toLocalDateTime(),
                        deliveredAt
                );

                orders.add(order);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return orders;
    }

    @Override
    public String addOrder(Orders orderData) {
        int val = 0;

        try (Connection con = DBConnectionUtil.getConnection()) {
            String sql = "insert into orders (customerid, darkstoreid, riderid, couponid, deliveryaddress, subtotal, discountamount, totalamount, status, ordered_at, delivered_at) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, orderData.getCustomerId());
            ps.setInt(2, orderData.getDarkStoreId());

            if (orderData.getRiderId() != null) {
                ps.setInt(3, orderData.getRiderId());
            } else {
                ps.setNull(3, Types.INTEGER);
            }

            if (orderData.getCouponId() != null) {
                ps.setInt(4, orderData.getCouponId());
            } else {
                ps.setNull(4, Types.INTEGER);
            }

            ps.setString(5, orderData.getDeliveryAddress());
            ps.setDouble(6, orderData.getSubtotal());
            ps.setDouble(7, orderData.getDiscountAmount());
            ps.setDouble(8, orderData.getTotalAmount());
            ps.setString(9, orderData.getStatus());
            ps.setTimestamp(10, Timestamp.valueOf(orderData.getOrderedAt()));

            if (orderData.getDeliveredAt() != null) {
                ps.setTimestamp(11, Timestamp.valueOf(orderData.getDeliveredAt()));
            } else {
                ps.setNull(11, Types.TIMESTAMP);
            }

            val = ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return val == 1 ? "Order Added Successfully" : "Order Not Added";
    }

    @Override
    public Orders updateOrder(Orders orderData) {
        try (Connection con = DBConnectionUtil.getConnection()) {
            String sql = "update orders set customerid = ?, darkstoreid = ?, riderid = ?, couponid = ?, deliveryaddress = ?, subtotal = ?, discountamount = ?, totalamount = ?, status = ?, ordered_at = ?, delivered_at = ? where id = ?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, orderData.getCustomerId());
            ps.setInt(2, orderData.getDarkStoreId());

            if (orderData.getRiderId() != null) {
                ps.setInt(3, orderData.getRiderId());
            } else {
                ps.setNull(3, Types.INTEGER);
            }

            if (orderData.getCouponId() != null) {
                ps.setInt(4, orderData.getCouponId());
            } else {
                ps.setNull(4, Types.INTEGER);
            }

            ps.setString(5, orderData.getDeliveryAddress());
            ps.setDouble(6, orderData.getSubtotal());
            ps.setDouble(7, orderData.getDiscountAmount());
            ps.setDouble(8, orderData.getTotalAmount());
            ps.setString(9, orderData.getStatus());
            ps.setTimestamp(10, Timestamp.valueOf(orderData.getOrderedAt()));

            if (orderData.getDeliveredAt() != null) {
                ps.setTimestamp(11, Timestamp.valueOf(orderData.getDeliveredAt()));
            } else {
                ps.setNull(11, Types.TIMESTAMP);
            }

            ps.setInt(12, orderData.getId());

            int val = ps.executeUpdate();

            if (val == 1) {
                return orderData;
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }


    @Override
    public String deleteOrder(int orderId) {
        int val = 0;

        try (Connection con = DBConnectionUtil.getConnection()) {

            String sql = "delete from orders where orderId = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, orderId);

            val = ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return val == 1 ? "Order Deleted Successfully" : "Order Not Found";
    }
}
