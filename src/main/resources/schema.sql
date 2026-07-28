CREATE DATABASE IF NOT EXISTS ecommerce_catalog;
USE ecommerce_catalog;

CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    email VARCHAR(100),
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) DEFAULT 'USER'
);

CREATE TABLE IF NOT EXISTS products (
    product_id INT AUTO_INCREMENT PRIMARY KEY,
    type VARCHAR(20) NOT NULL, -- 'PHYSICAL', 'DIGITAL', 'SUBSCRIPTION'
    name VARCHAR(100) NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    category VARCHAR(50) NOT NULL,
    image_path VARCHAR(255),
    
    -- Physical Product fields
    stock INT DEFAULT 0,
    weight DECIMAL(10, 2) DEFAULT 0.0,
    shipping_charge DECIMAL(10, 2) DEFAULT 0.0,
    
    -- Digital Product fields
    download_link VARCHAR(255),
    license_key VARCHAR(100),
    
    -- Subscription Product fields
    duration INT DEFAULT 0, -- in months
    billing_cycle VARCHAR(20) -- e.g., 'MONTHLY', 'ANNUALLY'
);

-- Creating indexes for frequently searched columns
CREATE INDEX idx_products_type ON products(type);
CREATE INDEX idx_products_category ON products(category);

-- Insert a default admin user (password is 'admin123' - for testing purposes)
INSERT INTO users (username, password, role) VALUES ('admin', 'admin123', 'ADMIN') ON DUPLICATE KEY UPDATE username='admin';

-- Create orders table
CREATE TABLE IF NOT EXISTS orders (
    order_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    product_id INT NOT NULL,
    product_name VARCHAR(100) NOT NULL,
    total_price DECIMAL(10, 2) NOT NULL,
    order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (product_id) REFERENCES products(product_id)
);
