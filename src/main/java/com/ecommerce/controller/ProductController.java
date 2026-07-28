package com.ecommerce.controller;

import com.ecommerce.exception.InvalidProductException;
import com.ecommerce.exception.ProductNotFoundException;
import com.ecommerce.model.Product;
import com.ecommerce.service.ProductService;

import java.util.List;

/**
 * Controller class to manage interactions between UI and Service layers.
 */
public class ProductController {

    private final ProductService productService;

    public ProductController() {
        this.productService = new ProductService();
    }

    public void addProduct(Product product) throws InvalidProductException {
        productService.addProduct(product);
    }

    public void updateProduct(Product product) throws InvalidProductException, ProductNotFoundException {
        productService.updateProduct(product);
    }

    public void deleteProduct(int productId) throws ProductNotFoundException, InvalidProductException {
        productService.deleteProduct(productId);
    }

    public Product getProductById(int productId) throws ProductNotFoundException, InvalidProductException {
        return productService.getProductById(productId);
    }

    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    public List<Product> searchProducts(String keyword) {
        return productService.searchProducts(keyword);
    }
}
