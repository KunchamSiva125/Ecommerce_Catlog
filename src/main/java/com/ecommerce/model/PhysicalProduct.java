package com.ecommerce.model;

import com.ecommerce.util.Constants;

/**
 * Represents a physical product that requires shipping.
 */
public class PhysicalProduct extends Product {
    private int stock;
    private double weight;
    private double shippingCharge;

    public PhysicalProduct() {
        super();
    }

    public PhysicalProduct(int productId, String name, double price, String category, String imagePath, double taxPercentage, int stock, double weight, double shippingCharge) {
        super(productId, name, price, category, imagePath, taxPercentage);
        this.stock = stock;
        this.weight = weight;
        this.shippingCharge = shippingCharge;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getShippingCharge() {
        return shippingCharge;
    }

    public void setShippingCharge(double shippingCharge) {
        this.shippingCharge = shippingCharge;
    }

    @Override
    public double calculateTax() {
        return getPrice() * (getTaxPercentage() / 100.0);
    }

    @Override
    public boolean isAvailable() {
        return stock > 0;
    }

    @Override
    public String getShippingInfo() {
        return String.format("Weight: %.2f kg, Shipping Charge: $%.2f", weight, shippingCharge);
    }

    @Override
    public String displayProductInfo() {
        return String.format("%s (Physical) - $%.2f - Stock: %d", getName(), getPrice(), stock);
    }

    @Override
    public String getType() {
        return Constants.TYPE_PHYSICAL;
    }
}
