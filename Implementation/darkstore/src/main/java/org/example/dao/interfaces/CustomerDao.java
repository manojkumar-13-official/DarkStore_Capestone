package org.example.dao.interfaces;

import org.example.entity.Customer;

import java.util.List;

public interface CustomerDao {
    Customer getCustomerById(int customerId);
    List<Customer> getAllCustomers();
    String addCustomer(Customer newCustomer);
    Customer updateCustomer(Customer updateCustomer);
    String deleteCustomer(int customerId);
}
