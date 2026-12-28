# 📦 Product Inventory Management System (PIMS)

A backend REST API application built using **Java and Spring Boot** to manage products and inventory efficiently. The system provides product management operations, inventory tracking, pagination, sorting, filtering, request validation, and centralized exception handling with MySQL database integration.

---

## 📌 Table of Contents

1. [Project Overview](#-project-overview)
2. [Features](#-features)
3. [Technology Stack](#-technology-stack)
4. [Project Architecture](#-project-architecture)
5. [Project Structure](#-project-structure)
6. [Product Details](#-product-details)
7. [REST API Endpoints](#-rest-api-endpoints)
8. [Pagination, Sorting and Filtering](#-pagination-sorting-and-filtering)
9. [Validation and Exception Handling](#-validation-and-exception-handling)
10. [Database Configuration](#-database-configuration)
11. [Installation and Setup](#-installation-and-setup)
12. [Running the Application](#-running-the-application)
13. [API Testing](#-api-testing)
14. [Testing](#-testing)
15. [Future Enhancements](#-future-enhancements)
16. [Author](#-author)

---

## 🚀 Project Overview

The Product Inventory Management System (PIMS) is a Spring Boot-based backend application designed to manage product information and inventory records.

The application provides RESTful APIs that allow users to perform CRUD operations on products, manage product quantities, retrieve product information, and organize inventory data.

It follows a layered architecture to maintain separation of concerns, code reusability, maintainability, and scalability.

The application uses MySQL for persistent data storage and Spring Data JPA with Hibernate for database operations.

## ✨ Features

### 1. Product Management
- Create new products.
- Retrieve all products.
- Retrieve product details by ID.
- Update existing product information.
- Delete products.
- Manage product categories.
- Maintain product prices and quantities.
- Track product status.

### 2. Inventory Management
- Maintain product stock quantities.
- Manage product availability.
- Track product creation and modification timestamps.
- Retrieve inventory information.

### 3. Pagination and Sorting
- Retrieve products using pagination.
- Sort products based on supported fields.
- Control page size.
- Navigate through product records efficiently.

### 4. Product Filtering
- Filter products based on supported criteria.
- Retrieve relevant inventory records.
- Improve product search and data retrieval.

### 5. Request Validation
- Validate incoming API requests.
- Check mandatory product fields.
- Validate product name length.
- Prevent negative product quantities.
- Validate positive product prices.

### 6. Exception Handling
- Centralized exception handling.
- Custom exception classes.
- Resource not found handling.
- Duplicate product handling.
- Invalid request handling.
- Validation error responses.

### 7. API Documentation
- Swagger UI integration.
- OpenAPI documentation.
- Interactive API testing.

### 8. Logging
- Application startup logging using SLF4J.
- Logging support for application debugging.

---

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming Language |
| Spring Boot | Backend Framework |
| Spring Web | REST API Development |
| Spring Data JPA | Database Operations |
| Hibernate | ORM Framework |
| MySQL | Relational Database |
| Maven | Dependency Management |
| Jakarta Validation | Request Validation |
| SLF4J | Logging |
| Swagger / OpenAPI | API Documentation |
| JUnit 5 | Unit Testing |
| Mockito | Mocking Framework |
| Postman | API Testing |
| Git & GitHub | Version Control |

---

## 🏗️ Project Architecture

The application follows a layered architecture.

```text
             Client / Postman
                    |
                    v
              REST Controller
                    |
                    v
               Service Layer
                    |
                    v
              Repository Layer
                    |
                    v
                 MySQL
```

### Layer Responsibilities

**1. Controller Layer**
- Handles incoming HTTP requests.
- Exposes REST API endpoints.
- Returns appropriate HTTP responses.
- Communicates with the service layer.

**2. Service Layer**
- Contains business logic.
- Processes product-related operations.
- Performs business validations.
- Coordinates repository operations.

**3. Repository Layer**
- Handles database interactions.
- Uses Spring Data JPA.
- Performs CRUD operations.
- Supports database queries.

**4. Entity Layer**
- Represents database tables.
- Defines entity attributes.
- Manages entity relationships and mappings.

**5. DTO Layer**
- Separates API request and response objects from database entities.
- Handles incoming and outgoing data.
- Helps maintain a clean API structure.

**6. Exception Layer**
- Handles application exceptions.
- Provides centralized error responses.
- Manages custom exceptions.

---

## 📂 Project Structure

```text
Product-Inventory-Management-System/
│
├── src/
│   │
│   ├── main/
│   │   │
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── pims/
│   │   │           │
│   │   │           ├── controller/
│   │   │           │
│   │   │           ├── dto/
│   │   │           │   ├── request/
│   │   │           │   └── response/
│   │   │           │
│   │   │           ├── entity/
│   │   │           │
│   │   │           ├── repository/
│   │   │           │
│   │   │           ├── service/
│   │   │           │   └── impl/
│   │   │           │
│   │   │           ├── exception/
│   │   │           │
│   │   │           └── ProductInventoryManagementApplication.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│       ├── java/
│       │   └── com/
│       │       └── pims/
│       │           └── ProductInventoryManagementApplicationTests.java
│       │
│       └── resources/
│           └── application.properties
│
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

*Note: The package structure above assumes that the recommended `com.pims` package has been applied throughout the application.*

---

## 📦 Product Details

The Product entity maintains the following information:

| Field | Description |
|---|---|
| id | Unique product identifier |
| name | Product name |
| category | Product category |
| quantity | Available stock quantity |
| price | Product price |
| status | Product status |
| createdAt | Product creation timestamp |
| updatedAt | Last modification timestamp |

### Automatic Timestamp Management

- `createdAt` is maintained when a product is created.
- `updatedAt` is maintained when a product is created or updated.
- JPA lifecycle callbacks are used for timestamp management.

---

## 🔗 REST API Endpoints

Base URL:

```text
http://localhost:8080/api/products
```

### Product CRUD Operations

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/products` | Create a product |
| GET | `/api/products` | Retrieve all products |
| GET | `/api/products/{id}` | Retrieve product by ID |
| PUT | `/api/products/{id}` | Update product |
| DELETE | `/api/products/{id}` | Delete product |

### Additional API Operations

The application also provides endpoints for:

- Paginated product retrieval.
- Sorted product retrieval.
- Product filtering.

Refer to Swagger UI for the exact endpoint paths, request parameters, and response structures implemented in the application.

---

## 📄 Pagination, Sorting and Filtering

The application supports pagination and sorting to retrieve product records efficiently.

### Pagination

Pagination helps retrieve records in smaller groups instead of loading all records at once.

### Sorting

Sorting allows product records to be arranged based on supported fields, such as:

- Product name
- Product price
- Product quantity
- Product ID

### Filtering

Filtering helps retrieve products based on supported product attributes and search criteria.

---

## 🛡️ Validation and Exception Handling

### Request Validation

The application uses Jakarta Bean Validation annotations.

Examples:

- `@NotBlank`
- `@Size`
- `@Positive`
- `@PositiveOrZero`

These validations help ensure that incoming product requests contain valid data.

### Custom Exceptions

The application uses custom exceptions for handling business-related errors.

Examples:

- `BadRequestException`
- `DuplicateResponseException`
- `ResourceNotFoundException`

### Global Exception Handling

Centralized exception handling is implemented using:

```java
@RestControllerAdvice
```

The application handles validation failures, resource-related errors, invalid requests, and other application exceptions through a centralized exception handler.

---

## 🗄️ Database Configuration

The application uses MySQL as its relational database.

### Create Database

Execute the following SQL command in MySQL:

```sql
CREATE DATABASE product_inventory_management_system_spring_boot;
```

### Configure Database Credentials

Configure the following environment variables:

```text
DB_URL=jdbc:mysql://localhost:3306/product_inventory_management_system_spring_boot

DB_USERNAME=root

DB_PASSWORD=your_mysql_password
```

The application reads database credentials from environment variables rather than storing passwords directly in source code.

### Hibernate Configuration

```properties
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false
spring.jpa.properties.hibernate.format_sql=true
```

---

## ⚙️ Installation and Setup

Follow these steps to run the project locally.

### Prerequisites

Make sure the following software is installed:

1. Java JDK 21
2. Spring Tool Suite (STS) or IntelliJ IDEA
3. MySQL Server
4. Maven
5. Git
6. Postman

### Step 1: Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/Product-Inventory-Management-System.git
```

### Step 2: Navigate to the Project

```bash
cd Product-Inventory-Management-System
```

### Step 3: Configure MySQL

Create the database and configure your database environment variables.

### Step 4: Build the Application

```bash
mvn clean install
```

### Step 5: Run the Application

```bash
mvn spring-boot:run
```

Alternatively, run the main application class from STS or your preferred IDE.

---

## ▶️ Running the Application

After successful startup, the application runs at:

```text
http://localhost:8080
```

The API base path is:

```text
http://localhost:8080/api/products
```

---

## 📑 API Testing

The REST APIs can be tested using Postman.

### Example: Create Product

**HTTP Method:** POST

**Endpoint:**

```text
http://localhost:8080/api/products
```

**Request Body:**

```json
{
    "name": "Laptop",
    "category": "Electronics",
    "quantity": 25,
    "price": 55000,
    "status": "ACTIVE"
}
```

Use the actual status values and request fields defined in your application.

### Swagger UI

The application provides interactive API documentation through Swagger UI.

Open:

```text
http://localhost:8080/swagger-ui/index.html
```

Use Swagger UI to explore available endpoints, inspect request and response models, and execute API requests.

---

## 🧪 Testing

The project uses the Spring Boot testing ecosystem.

### Testing Technologies

- JUnit 5
- Mockito
- Spring Boot Test

### Run Tests

Execute:

```bash
mvn test
```

To build the complete project and execute tests:

```bash
mvn clean verify
```

The test database should be configured separately from the development database.

---

## 🔮 Future Enhancements

Potential future improvements include:

- Spring Security authentication and authorization.
- Role-based access control.
- JWT-based authentication.
- Low-stock alerts.
- Inventory transaction history.
- Product image upload.
- Dashboard and reporting APIs.
- Docker containerization.
- CI/CD integration.

---

## 👨‍💻 Author

**Prajwal Raimal**

Java Full Stack Developer

**Technical Interests:**
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- REST API Development
- Data Structures and Algorithms

### Connect With Me

- GitHub: [Your GitHub Profile](https://github.com/YOUR_USERNAME)
- LinkedIn: [Your LinkedIn Profile](https://www.linkedin.com/in/YOUR_LINKEDIN_USERNAME/)

---

## ⭐ Support

If you find this project useful, consider giving it a ⭐ on GitHub.

Thank you for visiting the Product Inventory Management System repository!
