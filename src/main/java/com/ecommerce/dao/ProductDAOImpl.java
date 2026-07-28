package com.ecommerce.dao;

import com.ecommerce.database.DBConnection;
import com.ecommerce.exception.DatabaseException;
import com.ecommerce.exception.ProductNotFoundException;
import com.ecommerce.model.DigitalProduct;
import com.ecommerce.model.PhysicalProduct;
import com.ecommerce.model.Product;
import com.ecommerce.model.SubscriptionProduct;
import com.ecommerce.util.Constants;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of ProductDAO using JDBC.
 */
public class ProductDAOImpl implements ProductDAO {

    private final Connection connection;

    public ProductDAOImpl() {
        this.connection = DBConnection.getInstance().getConnection();
    }

    @Override
    public void addProduct(Product product) {
        String sql = "INSERT INTO products (type, name, price, category, image_path, tax_percentage, stock, weight, shipping_charge, download_link, license_key, duration, billing_cycle) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, product.getType());
            stmt.setString(2, product.getName());
            stmt.setDouble(3, product.getPrice());
            stmt.setString(4, product.getCategory());
            stmt.setString(5, product.getImagePath());
            stmt.setDouble(6, product.getTaxPercentage());

            if (product instanceof PhysicalProduct) {
                PhysicalProduct p = (PhysicalProduct) product;
                stmt.setInt(7, p.getStock());
                stmt.setDouble(8, p.getWeight());
                stmt.setDouble(9, p.getShippingCharge());
                stmt.setNull(10, Types.VARCHAR);
                stmt.setNull(11, Types.VARCHAR);
                stmt.setNull(12, Types.INTEGER);
                stmt.setNull(13, Types.VARCHAR);
            } else if (product instanceof DigitalProduct) {
                DigitalProduct d = (DigitalProduct) product;
                stmt.setNull(7, Types.INTEGER);
                stmt.setNull(8, Types.DECIMAL);
                stmt.setNull(9, Types.DECIMAL);
                stmt.setString(10, d.getDownloadLink());
                stmt.setString(11, d.getLicenseKey());
                stmt.setNull(12, Types.INTEGER);
                stmt.setNull(13, Types.VARCHAR);
            } else if (product instanceof SubscriptionProduct) {
                SubscriptionProduct s = (SubscriptionProduct) product;
                stmt.setNull(7, Types.INTEGER);
                stmt.setNull(8, Types.DECIMAL);
                stmt.setNull(9, Types.DECIMAL);
                stmt.setNull(10, Types.VARCHAR);
                stmt.setNull(11, Types.VARCHAR);
                stmt.setInt(12, s.getDuration());
                stmt.setString(13, s.getBillingCycle());
            }

            stmt.executeUpdate();
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    product.setProductId(generatedKeys.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Error adding product to database", e);
        }
    }

    @Override
    public void updateProduct(Product product) throws ProductNotFoundException {
        String sql = "UPDATE products SET name = ?, price = ?, category = ?, image_path = ?, tax_percentage = ?, stock = ?, weight = ?, shipping_charge = ?, " +
                "download_link = ?, license_key = ?, duration = ?, billing_cycle = ? WHERE product_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, product.getName());
            stmt.setDouble(2, product.getPrice());
            stmt.setString(3, product.getCategory());
            stmt.setString(4, product.getImagePath());
            stmt.setDouble(5, product.getTaxPercentage());

            if (product instanceof PhysicalProduct) {
                PhysicalProduct p = (PhysicalProduct) product;
                stmt.setInt(6, p.getStock());
                stmt.setDouble(7, p.getWeight());
                stmt.setDouble(8, p.getShippingCharge());
                stmt.setNull(9, Types.VARCHAR);
                stmt.setNull(10, Types.VARCHAR);
                stmt.setNull(11, Types.INTEGER);
                stmt.setNull(12, Types.VARCHAR);
            } else if (product instanceof DigitalProduct) {
                DigitalProduct d = (DigitalProduct) product;
                stmt.setNull(6, Types.INTEGER);
                stmt.setNull(7, Types.DECIMAL);
                stmt.setNull(8, Types.DECIMAL);
                stmt.setString(9, d.getDownloadLink());
                stmt.setString(10, d.getLicenseKey());
                stmt.setNull(11, Types.INTEGER);
                stmt.setNull(12, Types.VARCHAR);
            } else if (product instanceof SubscriptionProduct) {
                SubscriptionProduct s = (SubscriptionProduct) product;
                stmt.setNull(6, Types.INTEGER);
                stmt.setNull(7, Types.DECIMAL);
                stmt.setNull(8, Types.DECIMAL);
                stmt.setNull(9, Types.VARCHAR);
                stmt.setNull(10, Types.VARCHAR);
                stmt.setInt(11, s.getDuration());
                stmt.setString(12, s.getBillingCycle());
            }

            stmt.setInt(13, product.getProductId());

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new ProductNotFoundException("Product not found for update with ID: " + product.getProductId());
            }
        } catch (SQLException e) {
            throw new DatabaseException("Error updating product in database", e);
        }
    }

    @Override
    public void deleteProduct(int productId) throws ProductNotFoundException {
        // First, delete associated orders to prevent foreign key constraint violations
        String deleteOrdersSql = "DELETE FROM orders WHERE product_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(deleteOrdersSql)) {
            stmt.setInt(1, productId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Warning: Failed to delete associated orders or no orders found: " + e.getMessage());
        }

        String sql = "DELETE FROM products WHERE product_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, productId);
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new ProductNotFoundException("Product not found for deletion with ID: " + productId);
            }
        } catch (SQLException e) {
            throw new DatabaseException("Error deleting product from database: " + e.getMessage(), e);
        }
    }

    @Override
    public Product getProductById(int productId) throws ProductNotFoundException {
        String sql = "SELECT * FROM products WHERE product_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, productId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToProduct(rs);
                } else {
                    throw new ProductNotFoundException("Product not found with ID: " + productId);
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Error retrieving product from database", e);
        }
    }

    @Override
    public List<Product> getAllProducts() {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM products";
        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                products.add(mapResultSetToProduct(rs));
            }
        } catch (SQLException e) {
            throw new DatabaseException("Error retrieving products from database", e);
        }
        return products;
    }

    @Override
    public List<Product> searchProducts(String keyword) {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM products WHERE name LIKE ? OR category LIKE ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            String searchPattern = "%" + keyword + "%";
            stmt.setString(1, searchPattern);
            stmt.setString(2, searchPattern);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    products.add(mapResultSetToProduct(rs));
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Error searching products in database", e);
        }
        return products;
    }

    private Product mapResultSetToProduct(ResultSet rs) throws SQLException {
        String type = rs.getString("type");
        int productId = rs.getInt("product_id");
        String name = rs.getString("name");
        double price = rs.getDouble("price");
        String category = rs.getString("category");
        String imagePath = rs.getString("image_path");
        double taxPercentage = rs.getDouble("tax_percentage");

        if (Constants.TYPE_PHYSICAL.equals(type)) {
            int stock = rs.getInt("stock");
            double weight = rs.getDouble("weight");
            double shippingCharge = rs.getDouble("shipping_charge");
            return new PhysicalProduct(productId, name, price, category, imagePath, taxPercentage, stock, weight, shippingCharge);
        } else if (Constants.TYPE_DIGITAL.equals(type)) {
            String downloadLink = rs.getString("download_link");
            String licenseKey = rs.getString("license_key");
            return new DigitalProduct(productId, name, price, category, imagePath, taxPercentage, downloadLink, licenseKey);
        } else if (Constants.TYPE_SUBSCRIPTION.equals(type)) {
            int duration = rs.getInt("duration");
            String billingCycle = rs.getString("billing_cycle");
            return new SubscriptionProduct(productId, name, price, category, imagePath, taxPercentage, duration, billingCycle);
        } else {
            throw new DatabaseException("Unknown product type found in database: " + type);
        }
    }
}
