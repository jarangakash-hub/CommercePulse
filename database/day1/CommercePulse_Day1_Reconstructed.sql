-- CommercePulse
-- Day 1: Database table creation and sample data
-- Reconstructed from the SQL details available from our 8 December 2026 session.
-- IMPORTANT: Some original statements/rows could not be recovered exactly.
-- This is a consistent rebuild script, not a byte-for-byte copy of yesterday's SQL.
--
-- Run this only if you want to CREATE the tables in a fresh/empty ecommerce_db.
-- It uses CREATE TABLE IF NOT EXISTS and does not delete existing tables or data.
-- If your existing tables already exist, do NOT run the CREATE/INSERT sections again,
-- because that may add duplicate data. Keep this file as your project reference.

CREATE DATABASE IF NOT EXISTS ecommerce_db;
USE ecommerce_db;

-- 1. CUSTOMERS
CREATE TABLE IF NOT EXISTS customers (
    customer_id INT PRIMARY KEY AUTO_INCREMENT,
    customer_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    city VARCHAR(50),
    registration_date DATE
);

-- 2. CATEGORIES
CREATE TABLE IF NOT EXISTS categories (
    category_id INT PRIMARY KEY AUTO_INCREMENT,
    category_name VARCHAR(100) NOT NULL UNIQUE
);

-- 3. PRODUCTS
CREATE TABLE IF NOT EXISTS products (
    product_id INT PRIMARY KEY AUTO_INCREMENT,
    product_name VARCHAR(100) NOT NULL,
    category_id INT,
    price DECIMAL(10,2) NOT NULL,
    cost_price DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (category_id) REFERENCES categories(category_id)
);

-- 4. ORDERS
CREATE TABLE IF NOT EXISTS orders (
    order_id INT PRIMARY KEY AUTO_INCREMENT,
    customer_id INT NOT NULL,
    order_date DATE NOT NULL,
    order_status VARCHAR(30) NOT NULL,
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id)
);

-- 5. ORDER_ITEMS
CREATE TABLE IF NOT EXISTS order_items (
    order_item_id INT PRIMARY KEY AUTO_INCREMENT,
    order_id INT NOT NULL,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
    unit_price DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (order_id) REFERENCES orders(order_id),
    FOREIGN KEY (product_id) REFERENCES products(product_id),
    UNIQUE (order_id, product_id),
    CHECK (quantity > 0),
    CHECK (unit_price >= 0)
);

-- 6. PAYMENTS
CREATE TABLE IF NOT EXISTS payments (
    payment_id INT PRIMARY KEY AUTO_INCREMENT,
    order_id INT NOT NULL,
    payment_date DATE NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    payment_method VARCHAR(50),
    payment_status VARCHAR(30),
    FOREIGN KEY (order_id) REFERENCES orders(order_id)
);

-- SAMPLE DATA
-- The customer IDs in the actual database started at 1, not 101.
-- Therefore, these INSERTs intentionally let AUTO_INCREMENT create IDs 1-5.

INSERT INTO customers (customer_name, email, city, registration_date) VALUES
('Rahul', 'rahul@gmail.com', 'Hyderabad', '2026-12-01'),
('Priya', 'priya@gmail.com', 'Bangalore', '2026-12-02'),
('Kiran', 'kiran@gmail.com', 'Chennai', '2026-12-03'),
('Sneha', 'sneha@gmail.com', 'Hyderabad', '2026-12-04'),
('Arjun', 'arjun@gmail.com', 'Bangalore', '2026-12-05');

INSERT INTO categories (category_name) VALUES
('Electronics'),
('Clothing'),
('Furniture'),
('Books');

INSERT INTO products (product_name, category_id, price, cost_price) VALUES
('Laptop', 1, 55000.00, 42000.00),
('Mouse', 1, 800.00, 400.00),
('Keyboard', 1, 1500.00, 800.00),
('T-Shirt', 2, 700.00, 300.00),
('Office Chair', 3, 6500.00, 4000.00),
('SQL Book', 4, 500.00, 200.00);

-- Reconstructed order rows use the generated customer IDs 1-5.
INSERT INTO orders (customer_id, order_date, order_status) VALUES
(1, '2026-12-01', 'Delivered'),
(2, '2026-12-02', 'Delivered'),
(1, '2026-12-03', 'Shipped'),
(3, '2026-12-04', 'Delivered'),
(4, '2026-12-05', 'Delivered');

-- The four values in each recovered row represent:
-- order_id, product_id, quantity, unit_price.
INSERT INTO order_items (order_id, product_id, quantity, unit_price) VALUES
(1, 1, 1, 55000.00),
(1, 2, 2, 800.00),
(2, 3, 1, 1500.00),
(3, 4, 2, 700.00),
(4, 5, 1, 6500.00),
(5, 6, 1, 500.00);

INSERT INTO payments (order_id, payment_date, amount, payment_method, payment_status) VALUES
(1, '2026-12-01', 56600.00, 'UPI', 'Paid'),
(2, '2026-12-02', 1500.00, 'Card', 'Paid'),
(3, '2026-12-03', 1400.00, 'Cash', 'Paid'),
(4, '2026-12-04', 6500.00, 'UPI', 'Paid'),
(5, '2026-12-05', 500.00, 'Card', 'Pending');

-- CHECK THE TABLES AND DATA
SHOW TABLES;

SELECT * FROM customers;
SELECT * FROM categories;
SELECT * FROM products;
SELECT * FROM orders;
SELECT * FROM order_items;
SELECT * FROM payments;
