package com.ecommerce.util;

/**
 * Constants used throughout the application.
 */
public class Constants {
    public static final String TYPE_PHYSICAL = "PHYSICAL";
    public static final String TYPE_DIGITAL = "DIGITAL";
    public static final String TYPE_SUBSCRIPTION = "SUBSCRIPTION";

    // Database credentials and URL (hardcoded for demonstration purposes, typically
    // in properties file)
    public static final String DB_URL = "jdbc:mysql://localhost:3306/ecommerce_catalog?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    public static final String DB_USER = "root"; // Update as needed
    public static final String DB_PASSWORD = "system"; // Update as needed

    // UI Constants
    public static final String APP_TITLE = "E-commerce Catalog Management";
}
