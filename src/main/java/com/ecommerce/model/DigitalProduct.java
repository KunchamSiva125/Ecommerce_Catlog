package com.ecommerce.model;

import com.ecommerce.util.Constants;

/**
 * Represents a digital product like software or ebook.
 */
public class DigitalProduct extends Product {
    private String downloadLink;
    private String licenseKey;

    public DigitalProduct() {
        super();
    }

    public DigitalProduct(int productId, String name, double price, String category, String imagePath, double taxPercentage, String downloadLink, String licenseKey) {
        super(productId, name, price, category, imagePath, taxPercentage);
        this.downloadLink = downloadLink;
        this.licenseKey = licenseKey;
    }

    public String getDownloadLink() {
        return downloadLink;
    }

    public void setDownloadLink(String downloadLink) {
        this.downloadLink = downloadLink;
    }

    public String getLicenseKey() {
        return licenseKey;
    }

    public void setLicenseKey(String licenseKey) {
        this.licenseKey = licenseKey;
    }

    @Override
    public double calculateTax() {
        return getPrice() * (getTaxPercentage() / 100.0);
    }

    @Override
    public boolean isAvailable() {
        // Digital products are always available
        return true;
    }

    @Override
    public String getShippingInfo() {
        return "Delivered electronically via download link.";
    }

    @Override
    public String displayProductInfo() {
        return String.format("%s (Digital) - $%.2f", getName(), getPrice());
    }

    @Override
    public String getType() {
        return Constants.TYPE_DIGITAL;
    }
}
