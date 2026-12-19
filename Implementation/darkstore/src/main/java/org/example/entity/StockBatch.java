package org.example.entity;

import java.time.LocalDate;

public class StockBatch {
    private int id;
    private int productId;
    private int darkStoreId;
    private String batchNumber;
    private int quantityAvailable;
    private LocalDate expiryDate;

    public StockBatch() {
    }

    // Constructor without id (for INSERT)
    public StockBatch(int productId, int darkStoreId, String batchNumber, int quantityAvailable, LocalDate expiryDate) {
        this.productId = productId;
        this.darkStoreId = darkStoreId;
        this.batchNumber = batchNumber;
        this.quantityAvailable = quantityAvailable;
        this.expiryDate = expiryDate;
    }

    // Constructor with id (for SELECT / UPDATE)
    public StockBatch(int id, int productId, int darkStoreId, String batchNumber, int quantityAvailable, LocalDate expiryDate) {
        this.id = id;
        this.productId = productId;
        this.darkStoreId = darkStoreId;
        this.batchNumber = batchNumber;
        this.quantityAvailable = quantityAvailable;
        this.expiryDate = expiryDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getDarkStoreId() {
        return darkStoreId;
    }

    public void setDarkStoreId(int darkStoreId) {
        this.darkStoreId = darkStoreId;
    }

    public String getBatchNumber() {
        return batchNumber;
    }

    public void setBatchNumber(String batchNumber) {
        this.batchNumber = batchNumber;
    }

    public int getQuantityAvailable() {
        return quantityAvailable;
    }

    public void setQuantityAvailable(int quantityAvailable) {
        this.quantityAvailable = quantityAvailable;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    @Override
    public String toString() {
        return "StockBatch [id = " + id + ", productId = " + productId + ", darkStoreId = " + darkStoreId +
                ", batchNumber = " + batchNumber + ", quantityAvailable = " + quantityAvailable +
                ", expiryDate = " + expiryDate + "]";
    }
}