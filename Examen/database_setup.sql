-- Database setup script for the banking microservices
-- Run this script in MySQL to set up the database and initial data

-- Create database
CREATE DATABASE IF NOT EXISTS banco_db;
USE banco_db;

-- Create accounts table
CREATE TABLE IF NOT EXISTS cuenta (
    cuentaid BIGINT AUTO_INCREMENT PRIMARY KEY,
    titular VARCHAR(255) NOT NULL,
    saldo DECIMAL(15,2) DEFAULT 0.00,
    telefono VARCHAR(20),
    email VARCHAR(255)
);

-- Insert some sample accounts
INSERT INTO cuenta (titular, saldo, telefono, email) VALUES
('Juan Pérez', 1500.00, '555-0101', 'juan.perez@email.com'),
('María García', 2500.00, '555-0102', 'maria.garcia@email.com'),
('Carlos López', 1000.00, '555-0103', 'carlos.lopez@email.com'),
('Ana Martínez', 3000.00, '555-0104', 'ana.martinez@email.com'),
('Pedro Rodríguez', 750.00, '555-0105', 'pedro.rodriguez@email.com');

-- Show the created accounts
SELECT * FROM cuenta;

