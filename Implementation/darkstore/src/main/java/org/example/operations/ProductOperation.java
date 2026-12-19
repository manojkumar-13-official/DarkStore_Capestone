package org.example.operations;

import org.example.dao.classes.ProductDaoImpl;
import org.example.dao.interfaces.ProductDao;
import org.example.entity.Product;

import java.util.List;
import java.util.Scanner;

public class ProductOperation {

    public static void performOperation(Scanner sc) {
        ProductDao service = new ProductDaoImpl();
        boolean flag = true;

        while (flag) {
            System.out.println("---- Product Operation ----");
            System.out.println("1. Display Product By Id");
            System.out.println("2. Display All Products");
            System.out.println("3. Add New Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Exit from the operation");
            System.out.println();
            System.out.println("Enter the Choice : ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> {
                    System.out.println("Enter Product Id to fetch : ");
                    int productId = Integer.parseInt(sc.nextLine());

                    Product product = service.getProductById(productId);

                    if (product == null) {
                        System.out.println("No Product Available");
                    } else {
                        System.out.println(product.toString());
                    }
                }
                case 2 -> {
                    System.out.println("All Product Records");
                    List<Product> productsList = service.getAllProducts();

                    if (productsList.isEmpty()) {
                        System.out.println("No Products Available");
                    } else {
                        for (Product product : productsList) {
                            System.out.println(product.toString());
                        }
                    }
                }
                case 3 -> {
                    System.out.println("Add New Product Details");

                    System.out.println("Enter Product Name : ");
                    String name = sc.nextLine().trim();

                    System.out.println("Enter Product Price : ");
                    double price = Double.parseDouble(sc.nextLine().trim());

                    System.out.println("Enter Product Category : ");
                    String category = sc.nextLine().trim();

                    System.out.println("Enter Product Unit (e.g., 500 ml, 1 kg) : ");
                    String unit = sc.nextLine().trim();

                    Product product = new Product(name, price, category, unit);

                    System.out.println(service.addProduct(product));
                }
                case 4 -> {
                    System.out.println("Enter Product ID to update : ");
                    int productId = Integer.parseInt(sc.nextLine());

                    Product existing = service.getProductById(productId);
                    if (existing == null) {
                        System.out.println("Product Not Found with ID: " + productId);
                        break;
                    }

                    System.out.println("Press Enter to keep the current value.");

                    System.out.println("Enter Product Name (" + existing.getName() + ") : ");
                    String nameInput = sc.nextLine().trim();
                    if (!nameInput.isEmpty()) {
                        existing.setName(nameInput);
                    }

                    System.out.println("Enter Product Price (" + existing.getPrice() + ") : ");
                    String priceInput = sc.nextLine().trim();
                    if (!priceInput.isEmpty()) {
                        existing.setPrice(Double.parseDouble(priceInput));
                    }

                    System.out.println("Enter Product Category (" + existing.getCategory() + ") : ");
                    String categoryInput = sc.nextLine().trim();
                    if (!categoryInput.isEmpty()) {
                        existing.setCategory(categoryInput);
                    }

                    System.out.println("Enter Product Unit (" + existing.getUnit() + ") : ");
                    String unitInput = sc.nextLine().trim();
                    if (!unitInput.isEmpty()) {
                        existing.setUnit(unitInput);
                    }

                    Product updated = service.updateProduct(existing);

                    if (updated != null) {
                        System.out.println("Product Updated Successfully");
                    } else {
                        System.out.println("Product Not Updated");
                    }
                }
                case 5 -> {
                    System.out.println("Enter Product Id to Delete : ");
                    int deleteById = Integer.parseInt(sc.nextLine());

                    System.out.println(service.deleteProduct(deleteById));
                }
                case 6 -> {
                    System.out.println("Exit from the Product Operation");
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