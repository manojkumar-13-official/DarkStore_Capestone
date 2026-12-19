package org.example.service;

import org.example.dao.interfaces.ProductDao;
import org.example.entity.Product;

import java.util.List;

public class ProductService {

    public ProductDao productDao;

    public ProductService(ProductDao productDao){
        this.productDao = productDao;
    }

    public Product getProductById(int productId){
        return productDao.getProductById(productId);
    }

    public List<Product> getAllProducts(){
        return productDao.getAllProducts();
    }

    public String addProduct(Product productData){
        return productDao.addProduct(productData);
    }

    public Product updateProduct(Product productData){
        return productDao.updateProduct(productData);
    }

    public String deleteProduct(int productId){
        return productDao.deleteProduct(productId);
    }
}
