package com.ecommerce.exception;

/**
 * Exception thrown when product data is invalid (e.g., negative price, missing name).
 */
public class InvalidProductException extends Exception {
    
    public InvalidProductException(String message) {
        super(message);
    }
    
    public InvalidProductException(String message, Throwable cause) {
        super(message, cause);
    }
}
