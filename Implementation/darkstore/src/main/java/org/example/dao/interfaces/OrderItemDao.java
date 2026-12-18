package org.example.dao.interfaces;

import org.example.entity.OrderItem;

import java.util.List;

public interface OrderItemDao {
    OrderItem getOrderItemById(int orderItemId);

    List<OrderItem> getAllOrderItems();

    String addOrderItem(OrderItem orderItemData);

    OrderItem updateOrderItem(OrderItem orderItemData);

    String deleteOrderItem(int orderItemId);
}
