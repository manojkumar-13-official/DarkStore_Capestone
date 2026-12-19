package org.example.entity;

public class Product {
    private int id;
    private String name;
    private double price;
    private String category;
    private String unit;

    public Product() {
    }

    // Constructor without id (for INSERT)
    public Product(String name, double price, String category, String unit) {
        this.name = name;
        this.price = price;
        this.category = category;
        this.unit = unit;
    }

    // Constructor with id (for SELECT / UPDATE)
    public Product(int id, String name, double price, String category, String unit) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
        this.unit = unit;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    @Override
    public String toString() {
        return "Product [id = " + id + ", name = " + name + ", price = " + price +
                ", category = " + category + ", unit = " + unit + "]";
    }
}