 Product Management Backend Application
 
 Project Description - The Product Management Backend Application is a Java-based REST API project developed using Spring Boot. It provides backend functionality for managing product information through RESTful web services.
The application follows a layered architecture to maintain separation of concerns between API handling, business logic, and database operations. It uses Spring Data JPA for database interaction and follows a structured approach to backend development.

Technologies Used
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- IntelliJ IDEA
- Postman

 Project Architecture- 
 The application follows a layered architecture:
 Controller Layer: Handles incoming HTTP requests and provides REST API endpoints.
 Service Layer: Contains business logic and processes product-related operations.
 Repository Layer: Handles database interactions using Spring Data JPA.
 Entity Layer: Defines the Product entity and its database mapping.
 Config Layer: Maintains application configuration.

Project Structure

TrailProject/
│
└── src/main/java/com/example/TrailProject/
    │
    ├── Config/
    ├── Controller/
    │   └── productController.java
    │
    ├── Entity/
    │   └── Product.java
    │
    ├── Repository/
    │   └── ProductRepository.java
    │
    ├── Service/
    │   └── ProductService.java
    │
    └── TrailProjectApplication.java

Key Components:-
Product entity for managing product data.
ProductController for exposing REST APIs.
ProductService for handling product business logic.
ProductRepository for database operations using Spring Data JPA.

API Testing - Postman is used to test and validate the REST API endpoints.

## Application Goal

The main objective of this project is to understand and implement Spring Boot REST API development using layered architecture, database integration, and backend development best practices.
