-- Simple Database Schema for Student Record System

CREATE DATABASE IF NOT EXISTS student_db;
USE student_db;

DROP TABLE IF EXISTS students;

CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    department VARCHAR(50) NOT NULL
);

-- Index for optimized department search
CREATE INDEX idx_department ON students(department);

-- Insert Sample Data
INSERT INTO students (name, department) VALUES
('Alice Johnson', 'Computer Science'),
('Bob Smith', 'Electrical Engineering'),
('Charlie Brown', 'Computer Science');

