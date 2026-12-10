-- ==========================================================
-- Student Management System - Database Setup Script
-- ==========================================================
-- This is provided for reference / manual setup.
-- Note: The Spring Boot app (with spring.jpa.hibernate.ddl-auto=update)
-- will automatically create the database and table on startup.
-- Run this manually only if you prefer to set things up yourself.
-- ==========================================================

CREATE DATABASE IF NOT EXISTS student_db;
USE student_db;

CREATE TABLE IF NOT EXISTS students (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    roll_number     VARCHAR(20)  NOT NULL UNIQUE,
    name            VARCHAR(100) NOT NULL,
    email           VARCHAR(100) NOT NULL,
    phone           VARCHAR(15),
    department      VARCHAR(50)  NOT NULL,
    date_of_birth   DATE         NOT NULL,
    gender          VARCHAR(10),
    address         VARCHAR(255)
);

-- ==========================================================
-- Sample data (optional)
-- ==========================================================
INSERT INTO students (roll_number, name, email, phone, department, date_of_birth, gender, address)
VALUES
('CS001', 'Aarav Nair',     'aarav.nair@example.com',   '9876543210', 'Computer Science', '2003-05-12', 'Male',   'Kochi, Kerala'),
('CS002', 'Diya Menon',     'diya.menon@example.com',   '9876543211', 'Computer Science', '2003-08-21', 'Female', 'Kozhikode, Kerala'),
('EC001', 'Rohan Pillai',   'rohan.pillai@example.com', '9876543212', 'Electronics',      '2002-11-02', 'Male',   'Trivandrum, Kerala'),
('ME001', 'Sara Thomas',    'sara.thomas@example.com',  '9876543213', 'Mechanical',       '2003-01-15', 'Female', 'Thrissur, Kerala');

-- ==========================================================
-- Useful queries
-- ==========================================================
-- View all students
-- SELECT * FROM students;

-- Search by department
-- SELECT * FROM students WHERE department = 'Computer Science';

-- Update a student's phone number
-- UPDATE students SET phone = '9999999999' WHERE roll_number = 'CS001';

-- Delete a student
-- DELETE FROM students WHERE roll_number = 'CS001';
