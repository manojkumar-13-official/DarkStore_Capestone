package org.example.operations;

import org.example.dao.classes.KeyFeatureDaoImpl;
import org.example.exception.InSufficientStockException;
import org.example.exception.InvalidCouponException;
import org.example.service.KeyFeatureService;

import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class KeyFeatureOperation {

    public static void performOperation(Scanner sc) {
        KeyFeatureService service = new KeyFeatureService(new KeyFeatureDaoImpl());
        boolean flag = true;

        while (flag) {
            System.out.println("\n---- Key Functionalities & Reports ----");
            System.out.println("1. Place Order with Cart & Coupon (FR2 / BR1-BR4)");
            System.out.println("2. Update Order Status (packed / out_for_delivery / delivered) (FR3)");
            System.out.println("3. Cancel Order & Restore Stock (FR4)");
            System.out.println("4. Low-Stock & Restock Suggestions (FR5 / R1)");
            System.out.println("5. Expired Stock & Best-Selling Reports (R2 / R3)");
            System.out.println("6. Back to Main Menu");
            System.out.print("Enter Choice: ");

            try {
                int choice = Integer.parseInt(sc.nextLine().trim());

                switch (choice) {
                    case 1 -> {
                        System.out.print("Enter Customer ID: ");
                        int customerId = Integer.parseInt(sc.nextLine().trim());

                        System.out.print("Enter Dark Store ID: ");
                        int darkStoreId = Integer.parseInt(sc.nextLine().trim());

                        System.out.print("Enter Delivery Address: ");
                        String address = sc.nextLine().trim();

                        Map<Integer, Integer> cart = new LinkedHashMap<>();
                        while (true) {
                            System.out.print("Enter Product ID (or 0 to finish cart): ");
                            int productId = Integer.parseInt(sc.nextLine().trim());
                            if (productId == 0) break;

                            System.out.print("Enter Quantity: ");
                            int qty = Integer.parseInt(sc.nextLine().trim());
                            cart.put(productId, cart.getOrDefault(productId, 0) + qty);
                        }

                        if (cart.isEmpty()) {
                            System.out.println("Cart is empty. Order cancelled.");
                            break;
                        }

                        System.out.print("Enter Coupon Code (press Enter for none): ");
                        String couponCode = sc.nextLine().trim();

                        int orderId = service.placeOrderWithCart(customerId, darkStoreId, address, cart, couponCode);
                        System.out.println("Order placed successfully! Order ID: " + orderId);
                    }
                    case 2 -> {
                        System.out.print("Enter Order ID: ");
                        int orderId = Integer.parseInt(sc.nextLine().trim());

                        System.out.print("Enter New Status (packed / out_for_delivery / delivered): ");
                        String status = sc.nextLine().trim().toLowerCase();

                        Integer riderId = null;
                        if ("out_for_delivery".equals(status)) {
                            System.out.print("Enter Rider ID to assign: ");
                            riderId = Integer.parseInt(sc.nextLine().trim());
                        }

                        System.out.println(service.updateOrderStatus(orderId, status, riderId));
                    }
                    case 3 -> {
                        System.out.print("Enter Order ID to cancel: ");
                        int orderId = Integer.parseInt(sc.nextLine().trim());
                        System.out.println(service.cancelOrderAndRestoreStock(orderId));
                    }
                    case 4 -> {
                        System.out.print("Enter low-stock threshold (press Enter for 10): ");
                        String input = sc.nextLine().trim();
                        int threshold = input.isEmpty() ? 10 : Integer.parseInt(input);
                        service.printLowStockAndRestockReport(threshold);
                    }
                    case 5 -> service.printExpiredAndBestSellingReports();
                    case 6 -> flag = false;
                    default -> System.out.println("Invalid Choice. Enter 1 to 6.");
                }
            } catch (InSufficientStockException | InvalidCouponException e) {
                System.out.println("Order Rejected: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input: Please enter a valid number.");
            } catch (SQLException e) {
                System.out.println("Database Error: " + e.getMessage());
            }
        }
    }
}