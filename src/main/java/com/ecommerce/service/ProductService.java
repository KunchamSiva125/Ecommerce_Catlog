package com.ecommerce.service;

import com.ecommerce.dao.ProductDAO;
import com.ecommerce.dao.ProductDAOImpl;
import com.ecommerce.exception.InvalidProductException;
import com.ecommerce.exception.ProductNotFoundException;
import com.ecommerce.model.DigitalProduct;
import com.ecommerce.model.PhysicalProduct;
import com.ecommerce.model.Product;
import com.ecommerce.model.SubscriptionProduct;
import com.ecommerce.util.Validators;

import java.util.List;

/**
 * Service class handling business logic for products.
 */
public class ProductService {

    private final ProductDAO productDAO;

    public ProductService() {
        this.productDAO = new ProductDAOImpl();
    }
    
    // For testing/dependency injection
    public ProductService(ProductDAO productDAO) {
        this.productDAO = productDAO;
    }

    public void addProduct(Product product) throws InvalidProductException {
        validateProduct(product);
        productDAO.addProduct(product);
    }

    public void updateProduct(Product product) throws InvalidProductException, ProductNotFoundException {
        validateProduct(product);
        productDAO.updateProduct(product);
    }

    public void deleteProduct(int productId) throws ProductNotFoundException, InvalidProductException {
        Validators.validatePositive(productId, "Product ID");
        productDAO.deleteProduct(productId);
    }

    public Product getProductById(int productId) throws ProductNotFoundException, InvalidProductException {
        Validators.validatePositive(productId, "Product ID");
        return productDAO.getProductById(productId);
    }

    public List<Product> getAllProducts() {
        return productDAO.getAllProducts();
    }

    public List<Product> searchProducts(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllProducts();
        }
        return productDAO.searchProducts(keyword.trim());
    }

    /**
     * Validates common and specific product attributes.
     */
    private void validateProduct(Product product) throws InvalidProductException {
        if (product == null) {
            throw new InvalidProductException("Product cannot be null");
        }

        Validators.validateStringNotBlank(product.getName(), "Product Name");
        Validators.validatePositiveOrZero(product.getPrice(), "Price");
        Validators.validateStringNotBlank(product.getCategory(), "Category");

        if (product instanceof PhysicalProduct) {
            PhysicalProduct p = (PhysicalProduct) product;
            Validators.validatePositiveOrZero(p.getStock(), "Stock");
            Validators.validatePositiveOrZero(p.getWeight(), "Weight");
            Validators.validatePositiveOrZero(p.getShippingCharge(), "Shipping Charge");
        } else if (product instanceof DigitalProduct) {
            DigitalProduct d = (DigitalProduct) product;
            Validators.validateStringNotBlank(d.getDownloadLink(), "Download Link");
            // License key is optional according to requirements
        } else if (product instanceof SubscriptionProduct) {
            SubscriptionProduct s = (SubscriptionProduct) product;
            Validators.validatePositive(s.getDuration(), "Duration");
            Validators.validateStringNotBlank(s.getBillingCycle(), "Billing Cycle");
        } else {
            throw new InvalidProductException("Unknown product type");
        }
    }
}
