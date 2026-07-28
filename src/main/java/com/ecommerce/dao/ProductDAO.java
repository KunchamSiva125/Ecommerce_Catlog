package com.ecommerce.dao;

import com.ecommerce.model.Product;
import com.ecommerce.exception.ProductNotFoundException;

import java.util.List;

/**
 * Interface for Product Data Access Object.
 */
public interface ProductDAO {
    void addProduct(Product product);
    void updateProduct(Product product) throws ProductNotFoundException;
    void deleteProduct(int productId) throws ProductNotFoundException;
    Product getProductById(int productId) throws ProductNotFoundException;
    List<Product> getAllProducts();
    List<Product> searchProducts(String keyword);
}
