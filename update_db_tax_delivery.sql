USE ecommerce_catalog;
ALTER TABLE products ADD COLUMN tax_percentage DECIMAL(5,2) DEFAULT 0.0;
ALTER TABLE orders ADD COLUMN delivery_date TIMESTAMP NULL;
