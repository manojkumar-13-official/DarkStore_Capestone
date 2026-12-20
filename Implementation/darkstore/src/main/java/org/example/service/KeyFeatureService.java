package org.example.service;

import org.example.dao.interfaces.KeyFeatureDao;
import org.example.exception.InSufficientStockException;
import org.example.exception.InvalidCouponException;

import java.sql.SQLException;
import java.util.Map;

public class KeyFeatureService {

    private final KeyFeatureDao keyFeatureDao;

    public KeyFeatureService(KeyFeatureDao keyFeatureDao) {
        this.keyFeatureDao = keyFeatureDao;
    }

    public int placeOrderWithCart(int customerId, int darkStoreId, String deliveryAddress,
                                  Map<Integer, Integer> cart, String couponCode)
            throws InSufficientStockException, InvalidCouponException, SQLException {
        return keyFeatureDao.placeOrderWithCart(customerId, darkStoreId, deliveryAddress, cart, couponCode);
    }

    public String updateOrderStatus(int orderId, String newStatus, Integer riderId) throws SQLException {
        return keyFeatureDao.updateOrderStatus(orderId, newStatus, riderId);
    }

    public String cancelOrderAndRestoreStock(int orderId) throws SQLException {
        return keyFeatureDao.cancelOrderAndRestoreStock(orderId);
    }

    public void printLowStockAndRestockReport(int threshold) throws SQLException {
        keyFeatureDao.printLowStockAndRestockReport(threshold);
    }

    public void printExpiredAndBestSellingReports() throws SQLException {
        keyFeatureDao.printExpiredAndBestSellingReports();
    }
}