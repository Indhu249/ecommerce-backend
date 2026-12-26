# Product Catalog REST API

A RESTful Product Catalog API built using **Java 17 and Spring Boot 3.5.7**. The application supports product creation, retrieval, updating, and deletion using Spring Data JPA and PostgreSQL.

It also provides interactive API documentation through Swagger UI, Docker support, and deployment configuration for Render.

**Project Scope:** This application provides CRUD-based product and quantity management. It does not currently implement user registration, login, JWT authentication, role-based access control, order processing, stock movement history, or low-stock alerts.

## Live Application

| Resource | URL |
|---|---|
| Application | https://product-catalog-api-p8ye.onrender.com |
| Swagger UI | https://product-catalog-api-p8ye.onrender.com/swagger-ui/index.html |
| OpenAPI JSON | https://product-catalog-api-p8ye.onrender.com/v3/api-docs |
| Health / Message Endpoint | https://product-catalog-api-p8ye.onrender.com/fetch |

**Try the API:** Open Swagger UI to explore the available endpoints, provide request data, and execute API operations directly from your browser.

## Table of Contents

- [Project Overview](#project-overview)
- [Features](#features)
- [Technology Stack](#technology-stack)
- [Project Structure](#project-structure)
- [Product Model](#product-model)
- [API Endpoints](#api-endpoints)
- [Request Examples](#request-examples)
- [Validation and Error Handling](#validation-and-error-handling)
- [Swagger Documentation](#swagger-documentation)
- [Database Configuration](#database-configuration)
- [Run Locally](#run-locally)
- [Docker Setup](#docker-setup)
- [Render Deployment](#render-deployment)
- [Environment Variables](#environment-variables)
- [Running Tests](#running-tests)
- [Security](#security)
- [Future Improvements](#future-improvements)

## Project Overview

The Product Catalog API is a backend application designed to manage product information through RESTful web services.

It follows a layered architecture, separating controller, service, repository, and entity responsibilities.

The application uses:
- Spring Boot to build REST APIs.
- Spring Data JPA for database operations.
- Hibernate for ORM.
- PostgreSQL for persistent storage.
- H2 for demo and testing environments.
- Spring Security for application security configuration.
- Springdoc OpenAPI for interactive API documentation.

## Features

- Create new products.
- Retrieve all products.
- Retrieve an individual product using its ID.
- Update existing product information.
- Delete products.
- Request validation using Jakarta Bean Validation.
- Centralized HTTP status handling for missing products and invalid requests.
- PostgreSQL database integration.
- H2 database support for demo and testing.
- Interactive Swagger UI documentation.
- Docker containerization.
- Render deployment configuration.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| Spring Boot 3.5.7 | Backend framework |
| Spring Web | REST API development |
| Spring Data JPA | Database operations |
| Hibernate | ORM |
| Spring Security | Permit-all HTTP security configuration; no login or role-based authorization |
| PostgreSQL | Production database configuration |
| H2 Database | Demo and testing database |
| Jakarta Validation | Request validation |
| Maven | Build and dependency management |
| Swagger / OpenAPI | API documentation |
| Docker | Containerization |
| Render | Cloud deployment |
| JUnit / Spring Boot Test | Application testing |

## Project Structure

```text
TrailProject/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/TrailProject/
│   │   │       ├── Config/
│   │   │       │   └── ApiSecurityConfig.java
│   │   │       ├── Controller/
│   │   │       │   ├── ProductController.java
│   │   │       │   └── ProductRequest.java
│   │   │       ├── Entity/
│   │   │       │   └── Product.java
│   │   │       ├── Repository/
│   │   │       │   └── ProductRepository.java
│   │   │       └── Service/
│   │   │           └── ProductService.java
│   │   │
│   │   └── resources/
│   │       ├── application.properties
│   │       └── application-demo.properties
│   │
│   └── test/
│       ├── java/
│       └── resources/
│
├── .env.example
├── Dockerfile
├── docker-entrypoint.sh
├── compose.yaml
├── render.yaml
├── mvnw
├── mvnw.cmd
└── pom.xml
```

The application follows a layered backend architecture:

- **Controller:** Handles incoming HTTP requests and API responses.
- **Service:** Contains product-related business logic.
- **Repository:** Handles database access through Spring Data JPA.
- **Entity:** Represents the product data stored in the database.

## Product Model

The Product entity contains the following fields:

| Field | Data Type | Description |
|---|---|---|
| id | Long | Automatically generated product ID |
| name | String | Product name |
| quantity | Integer | Available product quantity |
| price | BigDecimal | Product price |

Example product:

```json
{
  "id": 1,
  "name": "Laptop",
  "quantity": 10,
  "price": 55000.00
}
```

## API Endpoints

Base URL:

```text
https://product-catalog-api-p8ye.onrender.com
```

### 1. Application Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/` | Redirects to Swagger UI |
| GET | `/fetch` | Returns application message |

### 2. Product CRUD Endpoints

| Method | Endpoint | Description | Success Status |
|---|---|---|---|
| POST | `/api/products` | Create a product | 201 Created |
| GET | `/api/products` | Retrieve all products | 200 OK |
| GET | `/api/products/{id}` | Retrieve a product by ID | 200 OK |
| PUT | `/api/products/{id}` | Update a product | 200 OK |
| DELETE | `/api/products/{id}` | Delete a product | 204 No Content |

### 3. Legacy API Endpoints

The application also retains the following legacy endpoint mappings:

| Method | Endpoint | Description |
|---|---|---|
| POST | `/addproduct` | Create a product |
| GET | `/fetchall` | Retrieve all products |
| PUT | `/modifyproduct/{id}` | Update a product |
| DELETE | `/deleteProduct/{id}` | Delete a product |

The `/api/products` endpoints are the recommended API paths for new integrations.

## Request Examples

### Create Product

**POST**

```text
/api/products
```

Request body:

```json
{
  "name": "Wireless Mouse",
  "quantity": 25,
  "price": 799.99
}
```

Expected success status: `201 Created`

### Retrieve All Products

**GET**

```text
/api/products
```

Returns the available product records.

### Retrieve Product by ID

**GET**

```text
/api/products/1
```

Returns the product associated with ID `1`.

### Update Product

**PUT**

```text
/api/products/1
```

Request body:

```json
{
  "name": "Wireless Keyboard",
  "quantity": 15,
  "price": 1299.00
}
```

Expected success status: `200 OK`

### Delete Product

**DELETE**

```text
/api/products/1
```

Expected success status: `204 No Content`

## Validation and Error Handling

The application uses Jakarta Bean Validation to validate incoming product requests.

| Field | Validation |
|---|---|
| name | Cannot be blank; maximum 255 characters |
| quantity | Required; minimum value is 0 |
| price | Required; minimum value is 0.00; maximum 12 integer digits and 2 decimal places |

### HTTP Status Codes

| Status Code | Meaning |
|---|---|
| 200 | Request successful |
| 201 | Product created successfully |
| 204 | Product deleted successfully |
| 400 | Invalid request or validation failure |
| 404 | Requested product not found |

The service layer handles missing products using HTTP 404 responses.

## Swagger Documentation

This project integrates Springdoc OpenAPI to provide interactive API documentation.

**Open Swagger UI:**

https://product-catalog-api-p8ye.onrender.com/swagger-ui/index.html

Swagger allows users to:

- Explore all available API endpoints.
- View request methods and parameters.
- Inspect request body schemas.
- Execute API requests directly.
- View API responses and HTTP status codes.

OpenAPI specification:

https://product-catalog-api-p8ye.onrender.com/v3/api-docs

## Database Configuration

The application supports PostgreSQL for persistent database storage and H2 for demo and test environments.

### PostgreSQL

Configure the following environment variables:

```properties
DATABASE_URL=jdbc:postgresql://localhost:5432/product_catalog
DATABASE_USERNAME=postgres
DATABASE_PASSWORD=your_database_password
DDL_AUTO=update
```

The application reads the database configuration from environment variables.

### H2 Demo Database

The project also includes an H2 demo configuration.

Run the application using the demo profile:

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=demo
```

On Windows:

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=demo"
```

The demo configuration uses an in-memory H2 database.

## Run Locally

### Prerequisites

- Java 17 or later
- Maven (optional, because the project includes Maven Wrapper)
- PostgreSQL (if using the PostgreSQL configuration)

### Step 1: Clone the repository

```bash
git clone https://github.com/Indhu249/Product-Catalog-and-Inventory-Management.git
```

### Step 2: Navigate to the application directory

```bash
cd ecommerce-backend/TrailProject
```

### Step 3: Configure the database

Set the required database environment variables or configure the demo profile.

For PostgreSQL, ensure the database exists and the credentials are correct.

### Step 4: Run the application

Using Maven Wrapper:

```bash
./mvnw spring-boot:run
```

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

### Step 5: Access the application

```text
http://localhost:8080
```

The root endpoint redirects to Swagger UI.

Swagger UI:

```text
http://localhost:8080/swagger-ui/index.html
```

## Docker Setup

The project includes a multi-stage Dockerfile and Docker Compose configuration.

The Docker Compose setup runs the Spring Boot application with PostgreSQL.

### Prerequisites

- Docker
- Docker Compose

### Step 1: Navigate to the project directory

```bash
cd TrailProject
```

### Step 2: Create the environment file

Copy `.env.example` to `.env` and configure a secure database password.

### Step 3: Build and start the containers

```bash
docker compose up --build
```

### Step 4: Access the application

```text
http://localhost:8080
```

To stop the containers:

```bash
docker compose down
```

To stop containers and remove the associated database volume:

```bash
docker compose down -v
```

**Warning:** The `-v` option removes the database volume and its stored data.

## Render Deployment

The application includes a Render Blueprint configuration.

The deployment configuration defines:

- A Docker-based web service.
- PostgreSQL database provisioning.
- Database connection environment variables.
- Application health-check configuration using `/fetch`.

### Live Deployment

Application:

https://product-catalog-api-p8ye.onrender.com

Swagger UI:

https://product-catalog-api-p8ye.onrender.com/swagger-ui/index.html

The application is configured to use the `PORT` environment variable supplied by the hosting platform, with `8080` as the default.

**Note:** Render free services may spin down after inactivity. The first request after inactivity may take longer while the application starts. Free database availability and retention are subject to Render's current plan limits.

## Environment Variables

The following environment variables are used by the application:

| Variable | Purpose |
|---|---|
| PORT | Application server port |
| DATABASE_URL | PostgreSQL JDBC connection URL |
| DATABASE_USERNAME | Database username |
| DATABASE_PASSWORD | Database password |
| DDL_AUTO | Hibernate schema management strategy |

Example:

```properties
PORT=8080
DATABASE_URL=jdbc:postgresql://localhost:5432/product_catalog
DATABASE_USERNAME=postgres
DATABASE_PASSWORD=your_secure_password
DDL_AUTO=update
```

Never commit actual database credentials or secret values to GitHub. Use environment variables and the hosting platform's secret configuration.

## Running Tests

Run the test suite using Maven Wrapper:

```bash
./mvnw test
```

On Windows:

```powershell
.\mvnw.cmd test
```

The project includes tests covering:

- Product CRUD operations.
- Request validation.
- Missing product handling.
- Public API accessibility.
- Swagger UI availability.
- OpenAPI documentation.

The test configuration uses an in-memory H2 database.

## Security

Spring Security is configured to permit all incoming requests.

- No username or password is required to access the APIs.
- Swagger UI is publicly accessible.
- API endpoints are publicly accessible.
- CSRF protection is disabled.
- HTTP Basic and form-based login are disabled.
- The application uses stateless security configuration.

**Important:** This is a public portfolio and demonstration project, not a production-secured application.

Anyone who can access the deployed API can create, update, or delete product records. Do not use this configuration for sensitive or production business data without implementing appropriate authentication, authorization, and additional security controls.

## Future Improvements

Potential enhancements for the project include:

- JWT-based authentication and authorization.
- Role-based access control.
- Pagination and sorting.
- Product search and filtering.
- Inventory stock movement history.
- Low-stock alerts.
- Inventory reports.
- DTO-based response models.
- Improved centralized exception handling.
- API rate limiting.
- Logging and monitoring.
- CI/CD pipeline integration.
- Additional integration and performance tests.

---

## Author

**Java Backend Developer**

Project: Product Catalog REST API

Technologies: Java, Spring Boot, Spring Data JPA, Hibernate, PostgreSQL, REST APIs, Docker, Swagger, and Render.

GitHub Repository:

https://github.com/Indhu249/Product-Catalog-and-Inventory-Management
