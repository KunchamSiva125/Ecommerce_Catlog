package com.ecommerce.util;

import com.ecommerce.exception.InvalidProductException;

/**
 * Utility class for common validations.
 */
public class Validators {
    
    public static void validateStringNotBlank(String value, String fieldName) throws InvalidProductException {
        if (value == null || value.trim().isEmpty()) {
            throw new InvalidProductException(fieldName + " cannot be blank.");
        }
    }
    
    public static void validatePositiveOrZero(double value, String fieldName) throws InvalidProductException {
        if (value < 0) {
            throw new InvalidProductException(fieldName + " must be zero or positive.");
        }
    }
    
    public static void validatePositive(int value, String fieldName) throws InvalidProductException {
        if (value <= 0) {
            throw new InvalidProductException(fieldName + " must be strictly positive.");
        }
    }

    public static void validatePositiveOrZero(int value, String fieldName) throws InvalidProductException {
        if (value < 0) {
            throw new InvalidProductException(fieldName + " must be zero or positive.");
        }
    }
}
