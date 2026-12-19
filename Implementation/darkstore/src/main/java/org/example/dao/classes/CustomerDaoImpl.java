package org.example.dao.classes;

import org.example.dao.interfaces.CustomerDao;
import org.example.entity.Customer;
import org.example.util.DBConnectionUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CustomerDaoImpl implements CustomerDao {
    @Override
    public Customer getCustomerById(int customerId) {
        Customer customer = null;
        try(Connection con = DBConnectionUtil.getConnection()){
            String sql = "select * from customer where id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1,customerId);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                customer = new Customer(rs.getInt("Id"),rs.getString("firstname"),rs.getString("lastname"),rs.getString("phone"),rs.getString("address"),rs.getString("pincode"));
            }

        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return customer;
    }

    @Override
    public List<Customer> getAllCustomers() {
        List<Customer> customers = new ArrayList<>();
        try(Connection con = DBConnectionUtil.getConnection()){
            String sql = "select * from customer";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Customer customer = new Customer(rs.getInt("id"),rs.getString("firstname"),rs.getString("lastname"),rs.getString("phone"),rs.getString("address"),rs.getString("pincode"));
                customers.add(customer);
            }

        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return customers;
    }

    @Override
    public String addCustomer(Customer newCustomer) {
        int val = 0;
        try(Connection con = DBConnectionUtil.getConnection()){
            String sql = "insert into customer(firstname,lastname,phone,address,pincode) values (?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, newCustomer.getFirstname());
            ps.setString(2, newCustomer.getLastname());
            ps.setString(3, newCustomer.getPhone());
            ps.setString(4, newCustomer.getAddress());
            ps.setString(5, newCustomer.getPincode());

            val = ps.executeUpdate();

        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return val == 1 ? "Customer Added Successfully":"Customer Not Added";
    }

    @Override
    public Customer updateCustomer(Customer updateCustomer) {
        try (Connection con = DBConnectionUtil.getConnection()) {

            String sql = "update customer set firstname = ?, lastname = ?, phone = ?, address = ?,pincode = ? WHERE id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, updateCustomer.getFirstname());
            ps.setString(2, updateCustomer.getLastname());
            ps.setString(3, updateCustomer.getPhone());
            ps.setString(4, updateCustomer.getAddress());
            ps.setString(5, updateCustomer.getPincode());
            ps.setInt(6, updateCustomer.getId());

            int val = ps.executeUpdate();

            if (val == 1) {
                return updateCustomer;
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    @Override
    public String deleteCustomer(int customerId) {
        int val = 0;
        try(Connection con = DBConnectionUtil.getConnection()){
            String sql = "delete from customer where id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1,customerId);

            val = ps.executeUpdate();
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return val == 1 ? "Customer Deleted Successfully":"Customer Not in the Resource";
    }
}
