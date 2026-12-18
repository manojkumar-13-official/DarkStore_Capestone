package org.example.dao.interfaces;

import org.example.entity.Orders;

import java.util.List;

public interface OrderDao {
    Orders getOrderById(int orderId);

    List<Orders> getAllOrders();

    String addOrder(Orders orderData);

    Orders updateOrder(Orders orderData);

    String deleteOrder(int orderId);
}
