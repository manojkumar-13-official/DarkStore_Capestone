package org.example.dao.classes;

import org.example.dao.interfaces.OrderItemDao;
import org.example.entity.OrderItem;
import org.example.util.DBConnectionUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OrderItemDaoImpl implements OrderItemDao {

    @Override
    public OrderItem getOrderItemById(int orderItemId) {
        OrderItem orderItem = null;

        try (Connection con = DBConnectionUtil.getConnection()) {
            String sql = "select * from orderitem where id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, orderItemId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                orderItem = new OrderItem(rs.getInt("id"), rs.getInt("orderid"), rs.getInt("productid"), rs.getInt("stockbatchid"), rs.getInt("quantity"), rs.getDouble("unitprice"), rs.getDouble("subtotal")
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return orderItem;
    }

    @Override
    public List<OrderItem> getAllOrderItems() {
        List<OrderItem> orderItems = new ArrayList<>();

        try (Connection con = DBConnectionUtil.getConnection()) {
            String sql = "select * from orderitem";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                OrderItem orderItem = new OrderItem(rs.getInt("id"), rs.getInt("orderid"), rs.getInt("productid"), rs.getInt("stockbatchid"), rs.getInt("quantity"), rs.getDouble("unitprice"), rs.getDouble("subtotal")
                );

                orderItems.add(orderItem);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return orderItems;
    }

    @Override
    public String addOrderItem(OrderItem orderItemData) {
        int val = 0;

        try (Connection con = DBConnectionUtil.getConnection()) {
            String sql = "insert into orderitem (orderid, productid, stockbatchid, quantity, unitprice, subtotal) values (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, orderItemData.getOrderId());
            ps.setInt(2, orderItemData.getProductId());
            ps.setInt(3, orderItemData.getStockBatchId());
            ps.setInt(4, orderItemData.getQuantity());
            ps.setDouble(5, orderItemData.getUnitPrice());
            ps.setDouble(6, orderItemData.getSubtotal());

            val = ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return val == 1 ? "Order Item Added Successfully" : "Order Item Not Added";
    }

    @Override
    public OrderItem updateOrderItem(OrderItem orderItemData) {
        try (Connection con = DBConnectionUtil.getConnection()) {
            String sql = "update orderitem set orderid = ?, productid = ?, stockbatchid = ?, quantity = ?, unitprice = ?, subtotal = ? where id = ?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, orderItemData.getOrderId());
            ps.setInt(2, orderItemData.getProductId());
            ps.setInt(3, orderItemData.getStockBatchId());
            ps.setInt(4, orderItemData.getQuantity());
            ps.setDouble(5, orderItemData.getUnitPrice());
            ps.setDouble(6, orderItemData.getSubtotal());
            ps.setInt(7, orderItemData.getId());

            int val = ps.executeUpdate();

            if (val == 1) {
                return orderItemData;
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    @Override
    public String deleteOrderItem(int orderItemId) {
        int val = 0;

        try (Connection con = DBConnectionUtil.getConnection()) {
            String sql = "delete from orderitem where id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, orderItemId);

            val = ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return val == 1 ? "Order Item Deleted Successfully" : "Order Item Not Found";
    }
}