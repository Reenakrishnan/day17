
USE order_service;

DROP VIEW IF EXISTS vw_order_summary;
DROP PROCEDURE IF EXISTS sp_place_order;
DROP TABLE IF EXISTS orders;

CREATE TABLE orders (
    order_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    customer_name VARCHAR(100) NOT NULL,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
    total_amount DECIMAL(10,2) NOT NULL,
    status VARCHAR(30) DEFAULT 'PLACED',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (product_id) REFERENCES products(product_id)
);

DELIMITER $$

CREATE PROCEDURE sp_place_order(
    IN p_product_id INT,
    IN p_quantity INT,
    OUT p_order_id BIGINT,
    OUT p_status VARCHAR(50)
)
BEGIN
    DECLARE v_stock INT DEFAULT NULL;
    DECLARE v_price DECIMAL(10,2);

    -- Handle a product ID that does not exist
    DECLARE CONTINUE HANDLER FOR NOT FOUND
        SET v_stock = NULL;

    SET p_order_id = NULL;

    START TRANSACTION;

    SELECT stock, price
    INTO v_stock, v_price
    FROM products
    WHERE product_id = p_product_id
    FOR UPDATE;

    IF v_stock IS NULL THEN
        SET p_status = 'PRODUCT_NOT_FOUND';
        ROLLBACK;

    ELSEIF p_quantity <= 0 THEN
        SET p_status = 'INVALID_QUANTITY';
        ROLLBACK;

    ELSEIF v_stock < p_quantity THEN
        SET p_status = 'INSUFFICIENT_STOCK';
        ROLLBACK;

    ELSE
        INSERT INTO orders
            (customer_name, product_id, quantity, total_amount, status)
        VALUES
            ('Test Customer', p_product_id, p_quantity,
             v_price * p_quantity, 'PLACED');

        SET p_order_id = LAST_INSERT_ID();

        UPDATE products
        SET stock = stock - p_quantity
        WHERE product_id = p_product_id;

        SET p_status = 'ORDER_PLACED';

        COMMIT;
    END IF;
END$$

DELIMITER ;

CREATE OR REPLACE VIEW vw_order_summary AS
SELECT
    o.order_id,
    o.customer_name,
    p.product_name,
    o.quantity,
    o.total_amount,
    o.status,
    o.created_at
FROM orders o
JOIN products p
    ON o.product_id = p.product_id;

SHOW TABLES;


SELECT * FROM vw_order_summary;
