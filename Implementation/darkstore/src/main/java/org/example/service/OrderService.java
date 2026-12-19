package org.example.service;

import org.example.dao.interfaces.OrderDao;
import org.example.entity.Orders;

import java.util.List;

public class OrderService {

    public OrderDao orderDao = null;

    public OrderService(OrderDao orderDao){
        this.orderDao = orderDao;
    }

    public Orders getOrderById(int orderId){
        return orderDao.getOrderById(orderId);
    }

    public List<Orders> getAllOrders(){
        return orderDao.getAllOrders();
    }

    public String addOrder(Orders orderData){
        return orderDao.addOrder(orderData);
    }

    public Orders updateOrder(Orders orderData){
        return orderDao.updateOrder(orderData);
    }

    public String deleteOrder(int orderId){
        return orderDao.deleteOrder(orderId);
    }
}
