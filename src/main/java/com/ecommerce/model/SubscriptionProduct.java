package com.ecommerce.model;

import com.ecommerce.util.Constants;

/**
 * Represents a subscription-based product like streaming service or magazine.
 */
public class SubscriptionProduct extends Product {
    private int duration; // in months
    private String billingCycle;

    public SubscriptionProduct() {
        super();
    }

    public SubscriptionProduct(int productId, String name, double price, String category, String imagePath, double taxPercentage, int duration, String billingCycle) {
        super(productId, name, price, category, imagePath, taxPercentage);
        this.duration = duration;
        this.billingCycle = billingCycle;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getBillingCycle() {
        return billingCycle;
    }

    public void setBillingCycle(String billingCycle) {
        this.billingCycle = billingCycle;
    }

    @Override
    public double calculateTax() {
        return getPrice() * (getTaxPercentage() / 100.0);
    }

    @Override
    public boolean isAvailable() {
        return true; // Subscriptions are generally always available to start
    }

    @Override
    public String getShippingInfo() {
        return "No shipping required. Active upon subscription.";
    }

    @Override
    public String displayProductInfo() {
        return String.format("%s (Subscription) - $%.2f/%s", getName(), getPrice(), billingCycle);
    }

    @Override
    public String getType() {
        return Constants.TYPE_SUBSCRIPTION;
    }
}
