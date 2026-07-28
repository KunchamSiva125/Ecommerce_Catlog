package com.ecommerce.model;

/**
 * Abstract base class for all products in the catalog.
 * Represents common properties and behaviors for products.
 */
public abstract class Product {
    private int productId;
    private String name;
    private double price;
    private String category;
    private String imagePath; // New field for image
    private double taxPercentage; // New field for custom tax

    public Product() {
    }

    public Product(int productId, String name, double price, String category, String imagePath, double taxPercentage) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.category = category;
        this.imagePath = imagePath;
        this.taxPercentage = taxPercentage;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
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

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public double getTaxPercentage() {
        return taxPercentage;
    }

    public void setTaxPercentage(double taxPercentage) {
        this.taxPercentage = taxPercentage;
    }

    // Abstract methods to enforce polymorphism
    public abstract double calculateTax();
    public abstract boolean isAvailable();
    public abstract String getShippingInfo();
    public abstract String displayProductInfo();
    
    // Abstract method to get product type string representation
    public abstract String getType();
}
