package org.example.entity;

public class OrderItem {
    private int id;
    private int orderId;
    private int productId;
    private int stockBatchId;
    private int quantity;
    private double unitPrice;
    private double subtotal;

    public OrderItem() {
    }

    // Constructor without id (for INSERT)
    public OrderItem(int orderId, int productId, int stockBatchId, int quantity, double unitPrice, double subtotal) {
        this.orderId = orderId;
        this.productId = productId;
        this.stockBatchId = stockBatchId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.subtotal = subtotal;
    }

    // Constructor with id (for SELECT / UPDATE)
    public OrderItem(int id, int orderId, int productId, int stockBatchId, int quantity, double unitPrice, double subtotal) {
        this.id = id;
        this.orderId = orderId;
        this.productId = productId;
        this.stockBatchId = stockBatchId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.subtotal = subtotal;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getStockBatchId() {
        return stockBatchId;
    }

    public void setStockBatchId(int stockBatchId) {
        this.stockBatchId = stockBatchId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    @Override
    public String toString() {
        return "OrderItem [id = " + id + ", orderId = " + orderId + ", productId = " + productId +
                ", stockBatchId = " + stockBatchId + ", quantity = " + quantity +
                ", unitPrice = " + unitPrice + ", subtotal = " + subtotal + "]";
    }
}