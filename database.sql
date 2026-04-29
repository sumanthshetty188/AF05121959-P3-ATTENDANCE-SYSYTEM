-- ============================================================
--  Attendance Management System - Database Setup
--  Run this file in MySQL before starting the application
-- ============================================================

-- Step 1: Create the database
CREATE DATABASE IF NOT EXISTS attendance_db;

-- Step 2: Use it
USE attendance_db;

-- Step 3: Create students table
CREATE TABLE IF NOT EXISTS students (
    id   INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

-- Step 4: Create attendance table
CREATE TABLE IF NOT EXISTS attendance (
    id         INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT,
    date       DATE,
    status     VARCHAR(10),
    FOREIGN KEY (student_id) REFERENCES students(id)
);

-- Step 5: Optional sample data
INSERT INTO students (id, name) VALUES
(1, 'Ravi Sharma'),
(2, 'Priya Patel'),
(3, 'Arjun Mehta');
