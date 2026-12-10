CREATE DATABASE IF NOT EXISTS ndagani_pos;

USE ndagani_pos;

CREATE TABLE IF NOT EXISTS users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(30) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    role ENUM('CASHIER', 'SUPERVISOR', 'ADMIN') NOT NULL
);

CREATE TABLE IF NOT EXISTS products (
    product_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(80) NOT NULL,
    category VARCHAR(40) NOT NULL,
    unit_price DECIMAL(10,2) NOT NULL,
    stock INT NOT NULL,
    reorder_level INT NOT NULL
);

CREATE TABLE IF NOT EXISTS sales (
    sale_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    sale_time DATETIME NOT NULL,
    payment_method ENUM('CASH', 'MPESA') NOT NULL,
    mpesa_code VARCHAR(10),
    total DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(user_id)
);

CREATE TABLE IF NOT EXISTS sale_items (
    sale_id INT NOT NULL,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
    line_total DECIMAL(10,2) NOT NULL,
    PRIMARY KEY (sale_id, product_id),
    FOREIGN KEY (sale_id) REFERENCES sales(sale_id),
    FOREIGN KEY (product_id) REFERENCES products(product_id)
);
--insert sample users

INSERT INTO users (username, password_hash, role)
VALUES
('Nicole','TEMP_HASH_ADMIN','ADMIN'),
('Samuel','TEMP_HASH_SUPERVISOR','SUPERVISOR'),
('Mary','TEMP_HASH_CASHIER','CASHIER');

INSERT INTO PRODUCTS(name,category,unit_price,stock,reorder_level)
VALUES
--fertilizers
('DAP Fertilizer 50kg', 'Fertilizers', 6500.00, 30, 5),
('CAN Fertlizer 50kg', 'Fertilizers',4200.00,25,5),
('NPK Fertilizer 50kg','Fertilizers',5800.00,20,5),
('Urea Fertilizer 50kg' ,'Fertilizers',550.00,15,5),

--Animal Feeds
('Dairy Meal 50kg', 'Animal Feeds',3200.00,40,8),
('Layers Mash 50kg', 'Animal Feeds',2800.00,35,8),
('Chick Mash 50kg', 'Animal Feeds',3000.00,20,5),
('Pig Growers Meal 50kg', 'Animal Feeds', 3500.00,18,5),

--seeds
('Hybrid Maize Seeds 2kg','Seeds',850.00,50,10),
('Beans Seeds 1kg','Seeds',350.00,40,10),
('Tomato Seeds 100g','Seeds',500.00,30,5),
('Cabbage Seeds 100g','Seeds',450.00,25,5),

--Veterinary supplies
('Dewormer 100ml','Veterinary Supplies',650.00,20,5),
('Tick Control 250ml','Veterinary Supplies',900.00,15,5),
('Antibiotic Injection 100ml','Veterinary Supplies',750.00,12,5);
