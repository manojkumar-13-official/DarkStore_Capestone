package org.example.service;

import org.example.dao.interfaces.OrderItemDao;
import org.example.entity.OrderItem;

import java.util.List;

public class OrderItemService {

    public OrderItemDao orderItemDao = null;

    public OrderItemService(OrderItemDao orderItemDao){
        this.orderItemDao = orderItemDao;
    }

    public OrderItem getOrderItemById(int orderItemId){
        return orderItemDao.getOrderItemById(orderItemId);
    }

    public List<OrderItem> getAllOrderItems(){
        return orderItemDao.getAllOrderItems();
    }

    public String addOrderItem(OrderItem orderItemData){
        return orderItemDao.addOrderItem(orderItemData);
    }

    public OrderItem updateOrderItem(OrderItem orderItemData){
        return orderItemDao.updateOrderItem(orderItemData);
    }

    public String deleteOrderItem(int orderItemId){
        return orderItemDao.deleteOrderItem(orderItemId);
    }
}
