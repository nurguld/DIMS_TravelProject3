# 🌍Travel Management System

This project is a robust, full-stack travel management application developed as part of the **SWE 212 Project Study 3**. This project was developed as a collaborative group effort.
It implements a secure infrastructure for managing tour bookings, traveler profiles, and login / log out operations using modern Java standards.

## 🚀 Technical Stack & Versions
To meet the strict project requirements, the following technologies and versions are utilized:
* **JDK:** Java 25.
* **Build Tool:** Gradle-Groovy version 9.2.1.
* **Security:** Spring Security version 3.5 framework.
* **Persistence:** Spring Data JPA (via Spring Boot Starter Data JPA 3.5.0).
* **Template Engine:** Thymeleaf version 3.1.3.
* **UI Framework:** Bootstrap version 5.0 for responsive design.
* **Database:** PostgreSQL.

## ✨ Key Features

### 🛡️ Authentication & Authorization
* **Role-Based Access Control (RBAC):** Implements two roles: `user` and `admin`.
* **Access Management:** Specific resources (pages, function and documents) are restricted based on user roles.
* **Security Filter Chain:** Unauthorized users attempting to access restricted "Admin" or "Rental" pages are informed of insufficient privileges and redirected to the login page.
* **CORS Policy:** Properly implemented and justified CORS policy ensures secure cross-origin requests.

### 🏗️ Architecture & Data Handling
* **DTO Pattern:** No Entity is ever passed directly to the views; all data transfers are handled through carefully designed DTOs.
* **CRUD Operations:** Complete implementation for three distinct tables, including two parent tables and one relation table.
* **Media Management:** Supports profile image uploads for passengers.


