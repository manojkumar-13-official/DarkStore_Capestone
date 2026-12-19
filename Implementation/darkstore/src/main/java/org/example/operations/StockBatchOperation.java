package org.example.operations;

import org.example.dao.classes.StockBatchDaoImpl;
import org.example.dao.interfaces.StockBatchDao;
import org.example.entity.StockBatch;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class StockBatchOperation {

    public static void performOperation(Scanner sc) {
        StockBatchDao service = new StockBatchDaoImpl();
        boolean flag = true;

        while (flag) {
            System.out.println("---- Stock Batch Operation ----");
            System.out.println("1. Display Stock Batch By Id");
            System.out.println("2. Display All Stock Batches");
            System.out.println("3. Add New Stock Batch");
            System.out.println("4. Update Stock Batch");
            System.out.println("5. Delete Stock Batch");
            System.out.println("6. Exit from the operation");
            System.out.println();
            System.out.println("Enter the Choice : ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> {
                    System.out.println("Enter Stock Batch Id to fetch : ");
                    int stockBatchId = Integer.parseInt(sc.nextLine());

                    StockBatch stockBatch = service.getStockBatchById(stockBatchId);

                    if (stockBatch == null) {
                        System.out.println("No Stock Batch Available");
                    } else {
                        System.out.println(stockBatch.toString());
                    }
                }
                case 2 -> {
                    System.out.println("All Stock Batch Records");
                    List<StockBatch> stockBatchesList = service.getAllStockBatch();

                    if (stockBatchesList.isEmpty()) {
                        System.out.println("No Stock Batches Available");
                    } else {
                        for (StockBatch stockBatch : stockBatchesList) {
                            System.out.println(stockBatch.toString());
                        }
                    }
                }
                case 3 -> {
                    System.out.println("Add New Stock Batch Details");

                    System.out.println("Enter Product Id : ");
                    int productId = Integer.parseInt(sc.nextLine().trim());

                    System.out.println("Enter Dark Store Id : ");
                    int darkStoreId = Integer.parseInt(sc.nextLine().trim());

                    System.out.println("Enter Batch Number : ");
                    String batchNumber = sc.nextLine().trim();

                    System.out.println("Enter Quantity Available : ");
                    int quantityAvailable = Integer.parseInt(sc.nextLine().trim());

                    System.out.println("Enter Expiry Date (yyyy-MM-dd) : ");
                    LocalDate expiryDate = LocalDate.parse(sc.nextLine().trim());

                    StockBatch stockBatch = new StockBatch(
                            productId,
                            darkStoreId,
                            batchNumber,
                            quantityAvailable,
                            expiryDate
                    );

                    System.out.println(service.addStockBatch(stockBatch));
                }
                case 4 -> {
                    System.out.println("Enter Stock Batch ID to update : ");
                    int stockBatchId = Integer.parseInt(sc.nextLine());

                    StockBatch existing = service.getStockBatchById(stockBatchId);
                    if (existing == null) {
                        System.out.println("Stock Batch Not Found with ID: " + stockBatchId);
                        break;
                    }

                    System.out.println("Press Enter to keep the current value.");

                    System.out.println("Enter Product Id (" + existing.getProductId() + ") : ");
                    String productInput = sc.nextLine().trim();
                    if (!productInput.isEmpty()) {
                        existing.setProductId(Integer.parseInt(productInput));
                    }

                    System.out.println("Enter Dark Store Id (" + existing.getDarkStoreId() + ") : ");
                    String storeInput = sc.nextLine().trim();
                    if (!storeInput.isEmpty()) {
                        existing.setDarkStoreId(Integer.parseInt(storeInput));
                    }

                    System.out.println("Enter Batch Number (" + existing.getBatchNumber() + ") : ");
                    String batchInput = sc.nextLine().trim();
                    if (!batchInput.isEmpty()) {
                        existing.setBatchNumber(batchInput);
                    }

                    System.out.println("Enter Quantity Available (" + existing.getQuantityAvailable() + ") : ");
                    String quantityInput = sc.nextLine().trim();
                    if (!quantityInput.isEmpty()) {
                        existing.setQuantityAvailable(Integer.parseInt(quantityInput));
                    }

                    System.out.println("Enter Expiry Date (" + existing.getExpiryDate() + ") [yyyy-MM-dd] : ");
                    String expiryInput = sc.nextLine().trim();
                    if (!expiryInput.isEmpty()) {
                        existing.setExpiryDate(LocalDate.parse(expiryInput));
                    }

                    StockBatch updated = service.updateStockBatch(existing);

                    if (updated != null) {
                        System.out.println("Stock Batch Updated Successfully");
                    } else {
                        System.out.println("Stock Batch Not Updated");
                    }
                }
                case 5 -> {
                    System.out.println("Enter Stock Batch Id to Delete : ");
                    int deleteById = Integer.parseInt(sc.nextLine());

                    System.out.println(service.deleteStockBatch(deleteById));
                }
                case 6 -> {
                    System.out.println("Exit from the Stock Batch Operation");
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