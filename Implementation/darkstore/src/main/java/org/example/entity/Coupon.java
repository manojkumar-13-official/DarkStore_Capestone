package org.example.entity;

import java.time.LocalDate;

public class Coupon {
    private int id;
    private String code;
    private LocalDate validity;
    private double discount;
    private String discountType;
    private double minAmount;

    public Coupon() {
        this.discountType = "flat";
        this.minAmount = 0.0;
    }

    // Constructor without id (for INSERT)
    public Coupon(String code, LocalDate validity, double discount, String discountType, double minAmount) {
        this.code = code;
        this.validity = validity;
        this.discount = discount;
        this.discountType = discountType;
        this.minAmount = minAmount;
    }

    // Constructor with id (for SELECT / UPDATE)
    public Coupon(int id, String code, LocalDate validity, double discount, String discountType, double minAmount) {
        this.id = id;
        this.code = code;
        this.validity = validity;
        this.discount = discount;
        this.discountType = discountType;
        this.minAmount = minAmount;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public LocalDate getValidity() {
        return validity;
    }

    public void setValidity(LocalDate validity) {
        this.validity = validity;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public String getDiscountType() {
        return discountType;
    }

    public void setDiscountType(String discountType) {
        this.discountType = discountType;
    }

    public double getMinAmount() {
        return minAmount;
    }

    public void setMinAmount(double minAmount) {
        this.minAmount = minAmount;
    }

    @Override
    public String toString() {
        return "Coupon [id = " + id + ", code = " + code + ", validity = " + validity +
                ", discount = " + discount + ", discountType = " + discountType +
                ", minAmount = " + minAmount + "]";
    }
}