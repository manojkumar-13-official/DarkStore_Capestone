package org.example.service;

import org.example.dao.interfaces.CustomerDao;
import org.example.entity.Customer;

import java.util.List;

public class CustomerService {
    CustomerDao customerDao = null;

    public CustomerService(CustomerDao customerDao){
        this.customerDao = customerDao;
    }


    public Customer getCustomerById(int customerId){
        return customerDao.getCustomerById(customerId);
    }

    public List<Customer> getAllCustomers(){
        return customerDao.getAllCustomers();
    }

    public String addCustomer(Customer newCustomer){
        return customerDao.addCustomer(newCustomer);
    }

    public Customer updateCustomer(Customer updateCustomer){
        return customerDao.updateCustomer(updateCustomer);
    }

    public String deleteCustomer(int customerId){
        return customerDao.deleteCustomer(customerId);
    }

}
