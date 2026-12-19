package org.example.operations;

import org.example.dao.classes.OrderItemDaoImpl;
import org.example.dao.interfaces.OrderItemDao;
import org.example.entity.OrderItem;

import java.util.List;
import java.util.Scanner;

public class OrderItemOperation {

    public static void performOperation(Scanner sc) {
        OrderItemDao service = new OrderItemDaoImpl();
        boolean flag = true;

        while (flag) {
            System.out.println("---- Order Item Operation ----");
            System.out.println("1. Display Order Item By Id");
            System.out.println("2. Display All Order Items");
            System.out.println("3. Add New Order Item");
            System.out.println("4. Update Order Item");
            System.out.println("5. Delete Order Item");
            System.out.println("6. Exit from the operation");
            System.out.println();
            System.out.println("Enter the Choice : ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> {
                    System.out.println("Enter Order Item Id to fetch : ");
                    int orderItemId = Integer.parseInt(sc.nextLine());

                    OrderItem orderItem = service.getOrderItemById(orderItemId);

                    if (orderItem == null) {
                        System.out.println("No Order Item Available");
                    } else {
                        System.out.println(orderItem.toString());
                    }
                }
                case 2 -> {
                    System.out.println("All Order Item Records");
                    List<OrderItem> orderItemsList = service.getAllOrderItems();

                    if (orderItemsList.isEmpty()) {
                        System.out.println("No Order Items Available");
                    } else {
                        for (OrderItem orderItem : orderItemsList) {
                            System.out.println(orderItem.toString());
                        }
                    }
                }
                case 3 -> {
                    System.out.println("Add New Order Item Details");

                    System.out.println("Enter Order Id : ");
                    int orderId = Integer.parseInt(sc.nextLine());

                    System.out.println("Enter Product Id : ");
                    int productId = Integer.parseInt(sc.nextLine());

                    System.out.println("Enter Stock Batch Id : ");
                    int stockBatchId = Integer.parseInt(sc.nextLine());

                    System.out.println("Enter Quantity : ");
                    int quantity = Integer.parseInt(sc.nextLine());

                    System.out.println("Enter Unit Price : ");
                    double unitPrice = Double.parseDouble(sc.nextLine());

                    double subtotal = quantity * unitPrice;

                    OrderItem orderItem = new OrderItem(
                            orderId,
                            productId,
                            stockBatchId,
                            quantity,
                            unitPrice,
                            subtotal
                    );

                    System.out.println(service.addOrderItem(orderItem));
                }
                case 4 -> {
                    System.out.println("Enter Order Item ID to update : ");
                    int orderItemId = Integer.parseInt(sc.nextLine());

                    OrderItem existing = service.getOrderItemById(orderItemId);
                    if (existing == null) {
                        System.out.println("Order Item Not Found with ID: " + orderItemId);
                        break;
                    }

                    System.out.println("Press Enter to keep the current value.");

                    System.out.println("Enter Order Id (" + existing.getOrderId() + ") : ");
                    String orderInput = sc.nextLine().trim();
                    if (!orderInput.isEmpty()) {
                        existing.setOrderId(Integer.parseInt(orderInput));
                    }

                    System.out.println("Enter Product Id (" + existing.getProductId() + ") : ");
                    String productInput = sc.nextLine().trim();
                    if (!productInput.isEmpty()) {
                        existing.setProductId(Integer.parseInt(productInput));
                    }

                    System.out.println("Enter Stock Batch Id (" + existing.getStockBatchId() + ") : ");
                    String batchInput = sc.nextLine().trim();
                    if (!batchInput.isEmpty()) {
                        existing.setStockBatchId(Integer.parseInt(batchInput));
                    }

                    System.out.println("Enter Quantity (" + existing.getQuantity() + ") : ");
                    String quantityInput = sc.nextLine().trim();
                    if (!quantityInput.isEmpty()) {
                        existing.setQuantity(Integer.parseInt(quantityInput));
                    }

                    System.out.println("Enter Unit Price (" + existing.getUnitPrice() + ") : ");
                    String priceInput = sc.nextLine().trim();
                    if (!priceInput.isEmpty()) {
                        existing.setUnitPrice(Double.parseDouble(priceInput));
                    }

                    existing.setSubtotal(existing.getQuantity() * existing.getUnitPrice());

                    OrderItem updated = service.updateOrderItem(existing);

                    if (updated != null) {
                        System.out.println("Order Item Updated Successfully");
                    } else {
                        System.out.println("Order Item Not Updated");
                    }
                }
                case 5 -> {
                    System.out.println("Enter Order Item Id to Delete : ");
                    int deleteById = Integer.parseInt(sc.nextLine());

                    System.out.println(service.deleteOrderItem(deleteById));
                }
                case 6 -> {
                    System.out.println("Exit from the Order Item Operation");
                    flag = false;
                }
                default -> {
                    System.out.println("Invalid Choice");
                    flag = false;
                }
            }
        }
    }
}