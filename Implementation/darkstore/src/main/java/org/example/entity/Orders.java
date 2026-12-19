package org.example.entity;

import java.time.LocalDateTime;

public class Orders {
    private int id;
    private int customerId;
    private int darkStoreId;
    private Integer riderId;
    private Integer couponId;
    private String deliveryAddress;
    private double subtotal;
    private double discountAmount;
    private double totalAmount;
    private String status;
    private LocalDateTime orderedAt;
    private LocalDateTime deliveredAt;

    public Orders() {
        this.discountAmount = 0.0;
        this.status = "placed";
        this.orderedAt = LocalDateTime.now();
    }

    // Constructor without id (for INSERT)
    public Orders(int customerId, int darkStoreId, Integer riderId, Integer couponId,
                 String deliveryAddress, double subtotal, double discountAmount, double totalAmount,
                 String status, LocalDateTime orderedAt, LocalDateTime deliveredAt) {
        this.customerId = customerId;
        this.darkStoreId = darkStoreId;
        this.riderId = riderId;
        this.couponId = couponId;
        this.deliveryAddress = deliveryAddress;
        this.subtotal = subtotal;
        this.discountAmount = discountAmount;
        this.totalAmount = totalAmount;
        this.status = status;
        this.orderedAt = orderedAt;
        this.deliveredAt = deliveredAt;
    }

    // Constructor with id (for SELECT / UPDATE)
    public Orders(int id, int customerId, int darkStoreId, Integer riderId, Integer couponId,
                 String deliveryAddress, double subtotal, double discountAmount, double totalAmount,
                 String status, LocalDateTime orderedAt, LocalDateTime deliveredAt) {
        this.id = id;
        this.customerId = customerId;
        this.darkStoreId = darkStoreId;
        this.riderId = riderId;
        this.couponId = couponId;
        this.deliveryAddress = deliveryAddress;
        this.subtotal = subtotal;
        this.discountAmount = discountAmount;
        this.totalAmount = totalAmount;
        this.status = status;
        this.orderedAt = orderedAt;
        this.deliveredAt = deliveredAt;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getDarkStoreId() {
        return darkStoreId;
    }

    public void setDarkStoreId(int darkStoreId) {
        this.darkStoreId = darkStoreId;
    }

    public Integer getRiderId() {
        return riderId;
    }

    public void setRiderId(Integer riderId) {
        this.riderId = riderId;
    }

    public Integer getCouponId() {
        return couponId;
    }

    public void setCouponId(Integer couponId) {
        this.couponId = couponId;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public double getDiscountAmount() {
        return discountAmount;
    }

    public void setDiscountAmount(double discountAmount) {
        this.discountAmount = discountAmount;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getOrderedAt() {
        return orderedAt;
    }

    public void setOrderedAt(LocalDateTime orderedAt) {
        this.orderedAt = orderedAt;
    }

    public LocalDateTime getDeliveredAt() {
        return deliveredAt;
    }

    public void setDeliveredAt(LocalDateTime deliveredAt) {
        this.deliveredAt = deliveredAt;
    }

    @Override
    public String toString() {
        return "Order [id = " + id + ", customerId = " + customerId + ", darkStoreId = " + darkStoreId +
                ", riderId = " + riderId + ", couponId = " + couponId + ", deliveryAddress = " + deliveryAddress +
                ", subtotal = " + subtotal + ", discountAmount = " + discountAmount + ", totalAmount = " + totalAmount +
                ", status = " + status + ", orderedAt = " + orderedAt + ", deliveredAt = " + deliveredAt + "]";
    }
}