package org.example.operations;

import org.example.entity.Customer;

import java.util.List;
import java.util.Scanner;

public class CustomerOperation {
    public static void performOperation(Scanner sc){
//        boolean flag = true;
//        while(flag){
//            System.out.println("---- Customer Operation ----");
//            System.out.println("1. Display Customer By Id ");
//            System.out.println("2. Display All Customers ");
//            System.out.println("3. Add New Customer ");
//            System.out.println("4. Update Customer ");
//            System.out.println("5. Delete Customer");
//            System.out.println("6. Exit from the operation ");
//            System.out.println();
//            System.out.println("Enter the Choice : ");
//            int choice = Integer.parseInt(sc.nextLine());
//            switch(choice){
//                case 1 ->{
//                    System.out.println("Enter customer Id to fetch : ");
//                    int customerId = Integer.parseInt(sc.nextLine());
//                    Customer customer = service.getCustomerById(customerId);
//                    if(customer == null){
//                        System.out.println("No Customer Available");
//                    }else{
//                        System.out.println(customer.toString());
//                    }
//                }
//                case 2 ->{
//                    System.out.println("All Customer Records ");
//                    List<Customer> customersList = service.getAllCustomers();
//                    if(customersList.isEmpty()){
//                        System.out.println("No Customers Available");
//                    }else{
//                        for(Customer customer:customersList){
//                            System.out.println(customer.toString());
//                        }
//                    }
//                }
//                case 3 ->{
//                    System.out.println("Added Customer Details ");
//                    System.out.println("Enter Customer First Name : ");
//                    String firstName = sc.nextLine();
//                    System.out.println("Enter Customer Last Name : ");
//                    String lastName = sc.nextLine();
//                    System.out.println("Enter Customer PhoneNumber : ");
//                    String phone = sc.nextLine();
//                    System.out.println("Enter Customer Address : ");
//                    String address = sc.nextLine();
//                    Customer customer = new Customer(firstName,lastName,phone,address);
//                    System.out.println(service.addCustomer(customer));
//                }
//                case 4 -> {
//
//                    System.out.println("Enter Customer ID : ");
//                    int customerId = sc.nextInt();
//                    sc.nextLine();
//
//                    System.out.println("Enter First Name : ");
//                    String firstName = sc.nextLine();
//
//                    System.out.println("Enter Last Name : ");
//                    String lastName = sc.nextLine();
//
//                    System.out.println("Enter Phone : ");
//                    String phone = sc.nextLine();
//
//                    System.out.println("Enter Address : ");
//                    String address = sc.nextLine();
//
//                    Customer updateCustomer = new Customer(customerId, firstName, lastName, phone, address);
//
//                    Customer updated = service.updateCustomer(updateCustomer);
//
//                    if (updated != null) {
//                        System.out.println("Customer Updated Successfully");
//                    } else {
//                        System.out.println("Customer Not Updated");
//                    }
//                }
//                case 5->{
//                    System.out.println("Enter Customer Id to Delete : ");
//                    int deleteById = Integer.parseInt(sc.nextLine());
//                    System.out.println(service.deleteCustomer(deleteById));
//                }
//                case 6 ->{
//                    System.out.println("Exit from the Customer Operation");
//                    flag = false;
//                }
//                default ->{
//                    System.out.println("Invalid Choice");
//                    flag = false;
//                }
//            }
//
//        }
    }
}
