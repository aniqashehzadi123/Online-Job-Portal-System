CREATE DATABASE IF NOT EXISTS job_portal;
USE job_portal;

-- USERS
CREATE TABLE users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    password VARCHAR(100),
    role ENUM('JOBSEEKER','EMPLOYER')
);

-- JOB LISTINGS
CREATE TABLE job_listings (
    job_id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(100),
    description TEXT,
    employer_name VARCHAR(100),
    salary_range VARCHAR(50),
    tags VARCHAR(200)
);

-- APPLICATIONS (NEW - FULLY FUNCTIONAL)
CREATE TABLE applications (
    application_id INT AUTO_INCREMENT PRIMARY KEY,
    job_id INT,
    job_title VARCHAR(100),
    seeker_email VARCHAR(100),
    seeker_name VARCHAR(100),
    status VARCHAR(20) DEFAULT 'Pending',
    applied_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- NOTIFICATIONS (NEW - FULLY FUNCTIONAL)
CREATE TABLE notifications (
    notification_id INT AUTO_INCREMENT PRIMARY KEY,
    user_email VARCHAR(100),
    message TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    is_read BOOLEAN DEFAULT FALSE
);
