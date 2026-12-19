package org.example.operations;

import org.example.dao.classes.OrderDaoImpl;
import org.example.entity.Orders;
import org.example.service.OrderService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class OrderOperation {
    public static void performOperation(Scanner sc) {
        OrderService service = new OrderService(new OrderDaoImpl());
        boolean flag = true;

        while (flag) {
            System.out.println("---- Order Operation ----");
            System.out.println("1. Display Order By Id");
            System.out.println("2. Display All Orders");
            System.out.println("3. Add New Order");
            System.out.println("4. Update Order");
            System.out.println("5. Delete Order");
            System.out.println("6. Exit from the operation");
            System.out.println();
            System.out.println("Enter the Choice : ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> {
                    System.out.println("Enter Order Id to fetch : ");
                    int orderId = Integer.parseInt(sc.nextLine());

                    Orders order = service.getOrderById(orderId);

                    if (order == null) {
                        System.out.println("No Order Available");
                    } else {
                        System.out.println(order.toString());
                    }
                }
                case 2 -> {
                    System.out.println("All Order Records");
                    List<Orders> ordersList = service.getAllOrders();

                    if (ordersList.isEmpty()) {
                        System.out.println("No Orders Available");
                    } else {
                        for (Orders order : ordersList) {
                            System.out.println(order.toString());
                        }
                    }
                }
                case 3 -> {
                    System.out.println("Add New Order Details");

                    System.out.println("Enter Customer Id : ");
                    int customerId = Integer.parseInt(sc.nextLine());

                    System.out.println("Enter Dark Store Id : ");
                    int darkStoreId = Integer.parseInt(sc.nextLine());

                    System.out.println("Enter Rider Id (press Enter for none) : ");
                    String riderInput = sc.nextLine().trim();
                    Integer riderId = riderInput.isEmpty() ? null : Integer.parseInt(riderInput);

                    System.out.println("Enter Coupon Id (press Enter for none) : ");
                    String couponInput = sc.nextLine().trim();
                    Integer couponId = couponInput.isEmpty() ? null : Integer.parseInt(couponInput);

                    System.out.println("Enter Delivery Address : ");
                    String deliveryAddress = sc.nextLine();

                    System.out.println("Enter Subtotal : ");
                    double subtotal = Double.parseDouble(sc.nextLine());

                    System.out.println("Enter Discount Amount (press Enter for 0.0) : ");
                    String discountInput = sc.nextLine().trim();
                    double discountAmount = discountInput.isEmpty() ? 0.0 : Double.parseDouble(discountInput);

                    double totalAmount = subtotal - discountAmount;

                    System.out.println("Enter Order Status (press Enter for 'placed') : ");
                    String statusInput = sc.nextLine().trim();
                    String status = statusInput.isEmpty() ? "placed" : statusInput.toLowerCase();

                    System.out.println("Enter Ordered At (yyyy-MM-ddTHH:mm:ss, press Enter for now) : ");
                    String orderedAtInput = sc.nextLine().trim();
                    LocalDateTime orderedAt = orderedAtInput.isEmpty()
                            ? LocalDateTime.now()
                            : LocalDateTime.parse(orderedAtInput);

                    System.out.println("Enter Delivered At (yyyy-MM-ddTHH:mm:ss, press Enter for none) : ");
                    String deliveredAtInput = sc.nextLine().trim();
                    LocalDateTime deliveredAt = deliveredAtInput.isEmpty()
                            ? null
                            : LocalDateTime.parse(deliveredAtInput);

                    Orders order = new Orders(
                            customerId,
                            darkStoreId,
                            riderId,
                            couponId,
                            deliveryAddress,
                            subtotal,
                            discountAmount,
                            totalAmount,
                            status,
                            orderedAt,
                            deliveredAt
                    );

                    System.out.println(service.addOrder(order));
                }
                case 4 -> {
                    System.out.println("Enter Order ID to update : ");
                    int orderId = Integer.parseInt(sc.nextLine());

                    Orders existing = service.getOrderById(orderId);
                    if (existing == null) {
                        System.out.println("Order Not Found with ID: " + orderId);
                        break;
                    }

                    System.out.println("Press Enter to keep the current value.");

                    System.out.println("Enter Customer Id (" + existing.getCustomerId() + ") : ");
                    String customerInput = sc.nextLine().trim();
                    if (!customerInput.isEmpty()) {
                        existing.setCustomerId(Integer.parseInt(customerInput));
                    }

                    System.out.println("Enter Dark Store Id (" + existing.getDarkStoreId() + ") : ");
                    String storeInput = sc.nextLine().trim();
                    if (!storeInput.isEmpty()) {
                        existing.setDarkStoreId(Integer.parseInt(storeInput));
                    }

                    System.out.println("Enter Rider Id (" + existing.getRiderId() + ") : ");
                    String riderInput = sc.nextLine().trim();
                    if (!riderInput.isEmpty()) {
                        existing.setRiderId(Integer.parseInt(riderInput));
                    }

                    System.out.println("Enter Coupon Id (" + existing.getCouponId() + ") : ");
                    String couponInput = sc.nextLine().trim();
                    if (!couponInput.isEmpty()) {
                        existing.setCouponId(Integer.parseInt(couponInput));
                    }

                    System.out.println("Enter Delivery Address (" + existing.getDeliveryAddress() + ") : ");
                    String addressInput = sc.nextLine().trim();
                    if (!addressInput.isEmpty()) {
                        existing.setDeliveryAddress(addressInput);
                    }

                    System.out.println("Enter Subtotal (" + existing.getSubtotal() + ") : ");
                    String subtotalInput = sc.nextLine().trim();
                    if (!subtotalInput.isEmpty()) {
                        existing.setSubtotal(Double.parseDouble(subtotalInput));
                    }

                    System.out.println("Enter Discount Amount (" + existing.getDiscountAmount() + ") : ");
                    String discountInput = sc.nextLine().trim();
                    if (!discountInput.isEmpty()) {
                        existing.setDiscountAmount(Double.parseDouble(discountInput));
                    }

                    existing.setTotalAmount(existing.getSubtotal() - existing.getDiscountAmount());

                    System.out.println("Enter Order Status (" + existing.getStatus() + ") : ");
                    String statusInput = sc.nextLine().trim();
                    if (!statusInput.isEmpty()) {
                        existing.setStatus(statusInput.toLowerCase());
                    }

                    System.out.println("Enter Ordered At (" + existing.getOrderedAt() + ") [yyyy-MM-ddTHH:mm:ss] : ");
                    String orderedAtInput = sc.nextLine().trim();
                    if (!orderedAtInput.isEmpty()) {
                        existing.setOrderedAt(LocalDateTime.parse(orderedAtInput));
                    }

                    System.out.println("Enter Delivered At (" + existing.getDeliveredAt() + ") [yyyy-MM-ddTHH:mm:ss] : ");
                    String deliveredAtInput = sc.nextLine().trim();
                    if (!deliveredAtInput.isEmpty()) {
                        existing.setDeliveredAt(LocalDateTime.parse(deliveredAtInput));
                    }

                    Orders updated = service.updateOrder(existing);

                    if (updated != null) {
                        System.out.println("Order Updated Successfully");
                    } else {
                        System.out.println("Order Not Updated");
                    }
                }
                case 5 -> {
                    System.out.println("Enter Order Id to Delete : ");
                    int deleteById = Integer.parseInt(sc.nextLine());

                    System.out.println(service.deleteOrder(deleteById));
                }
                case 6 -> {
                    System.out.println("Exit from the Order Operation");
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
