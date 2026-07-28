package com.ecommerce.exception;

/**
 * Exception thrown when a product cannot be found in the database.
 */
public class ProductNotFoundException extends Exception {
    
    public ProductNotFoundException(String message) {
        super(message);
    }
    
    public ProductNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
