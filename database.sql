CREATE DATABASE order_service;

USE order_service;


CREATE TABLE products (
    product_id INT PRIMARY KEY AUTO_INCREMENT,
    product_name VARCHAR(100) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    stock INT NOT NULL
);



CREATE TABLE orders (
    order_id INT PRIMARY KEY AUTO_INCREMENT,
    customer_name VARCHAR(100) NOT NULL,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
    total_amount DECIMAL(10,2) NOT NULL,
    status VARCHAR(30) DEFAULT 'PENDING',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (product_id)
    REFERENCES products(product_id)
);


INSERT INTO products (product_name, price, stock)
VALUES
('Laptop', 50000.00, 10),
('Mobile', 20000.00, 20),
('Headphones', 2000.00, 50),
('Keyboard', 1500.00, 30),
('Mouse', 800.00, 40);


SELECT * FROM products;
SHOW TABLES;