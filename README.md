# CustomerApp – Spring Boot & MySQL

CustomerApp is a simple one-page web application built with Spring Boot.
It allows users to manage customer records using basic CRUD operations.

---

## Features
- Add new customer (Name, Email, Phone)
- View customer list in a table
- Edit customer details
- Delete customer records
- Input validation (unique email, numeric phone)

---

## Tech Stack
- Java (recommended: Java 17)
- Spring Boot
- Thymeleaf
- MySQL (XAMPP)
- Maven Wrapper

---

## Prerequisites
- Java JDK 17 (or compatible)
- XAMPP (MySQL)
- Git (optional)

---

## How to Run the Project

### 1. Start MySQL (XAMPP)
- Open XAMPP
- Start MySQL
- Note the MySQL port (commonly 3306 or 3307)

---

### 2. Create Database
Create a database named:

customer_app

Using SQL:
CREATE DATABASE customer_app;

---

### 3. Configure Database Connection
Edit the file:

src/main/resources/application.properties

Example configuration (adjust if needed):

spring.datasource.url=jdbc:mysql://localhost:3307/customer_app?useSSL=false&serverTimezone=UTC  
spring.datasource.username=root  
spring.datasource.password=  
spring.jpa.hibernate.ddl-auto=update  
spring.jpa.show-sql=true  

---

### 4. Run the Application
From the project root directory, run:

chmod +x mvnw  
./mvnw spring-boot:run  

---

### 5. Access the Application
Open your browser and go to:

http://localhost:8080

Database tables will be created automatically on first run.

---

## Notes
- Email must be unique.
- Phone number accepts digits only (auto-formatted).
- Project intentionally kept simple as a practical test.

---


