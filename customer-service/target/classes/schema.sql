-- 1. Drop tables if they exist to ensure a clean start
DROP TABLE IF EXISTS customer;

-- 2. Create the Parent Table: CUSTOMER
CREATE TABLE customer (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    created_at DATE DEFAULT CURRENT_DATE
);
