package org.example.dao.interfaces;

import org.example.entity.Product;

import java.util.List;

public interface ProductDao {
    Product getProductById(int productId);
    List<Product> getAllProducts();
    String addProduct(Product productData);
    Product updateProduct(Product productData);
    String deleteProduct(int productId);
}
