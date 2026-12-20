package org.example.dao.interfaces;


import org.example.exception.InSufficientStockException;
import org.example.exception.InvalidCouponException;

import java.sql.SQLException;
import java.util.Map;

public interface KeyFeatureDao {

    int placeOrderWithCart(int customerId, int darkStoreId, String deliveryAddress, Map<Integer, Integer> cart, String couponCode) throws InSufficientStockException, InvalidCouponException, SQLException;

    String updateOrderStatus(int orderId, String newStatus, Integer riderId) throws SQLException;

    String cancelOrderAndRestoreStock(int orderId) throws SQLException;

    void printLowStockAndRestockReport(int threshold) throws SQLException;

    void printExpiredAndBestSellingReports() throws SQLException;
}