# Complete Architecture and Design Documentation
## Employee Management System (EMS)

This document provides a comprehensive overview of the architecture, database design, request lifecycles, and key design decisions for the Employee Management System.

---

## 1. Project Architecture

The application is built using a **Layered Architecture** (also known as N-Tier Architecture) powered by **Spring Boot 3**. This separation of concerns ensures that the application is maintainable, scalable, and testable.

*   **Presentation Layer (UI):** Thymeleaf templates + Bootstrap 5. Responsible for rendering the views to the client.
*   **Controller Layer:** Spring MVC `@Controller` classes. Handles incoming HTTP requests, binds data, and delegates business logic to the service layer.
*   **Service Layer:** Contains the core business logic (`@Service`). Acts as an intermediary between controllers and repositories, handling transactions and complex operations.
*   **Data Access Layer (Repository):** Spring Data JPA `@Repository` interfaces. Abstracts the database operations and provides CRUD functionality.
*   **Domain Layer (Entity):** JPA `@Entity` classes representing the database tables.

---

## 2. Folder Structure

```text
EmployeeManagementSystem/
├── src/main/java/com/example/employeemanagement/
│   ├── EmployeeManagementSystemApplication.java   # Main entry point
│   ├── config/                                  # Configuration (Security, Swagger, etc.)
│   │   ├── SecurityConfig.java
│   │   ├── OpenApiConfig.java
│   │   └── DataInitializer.java                 # Seed data
│   ├── controller/                              # Web Controllers
│   │   ├── HomeController.java
│   │   ├── AuthController.java
│   │   ├── EmployeeController.java
│   │   └── DepartmentController.java
│   ├── dto/                                     # Data Transfer Objects
│   │   ├── EmployeeDto.java
│   │   └── DepartmentDto.java
│   ├── entity/                                  # JPA Entities
│   │   ├── Employee.java
│   │   └── Department.java
│   ├── exception/                               # Global Error Handling
│   │   ├── GlobalExceptionHandler.java
│   │   └── ResourceNotFoundException.java
│   ├── repository/                              # Spring Data JPA Repositories
│   │   ├── EmployeeRepository.java
│   │   └── DepartmentRepository.java
│   └── service/                                 # Business Logic Interfaces & Implementations
│       ├── EmployeeService.java
│       ├── EmployeeServiceImpl.java
│       ├── DepartmentService.java
│       └── DepartmentServiceImpl.java
├── src/main/resources/
│   ├── application.properties                   # DB & Spring configurations
│   ├── static/                                  # Static assets (CSS, JS, images)
│   │   ├── css/style.css
│   │   └── js/main.js
│   └── templates/                               # Thymeleaf HTML views
│       ├── fragments/layout.html
│       ├── employees/
│       ├── departments/
│       ├── dashboard.html
│       └── login.html
└── pom.xml                                      # Maven dependencies
```

---

## 3. Database Design & ER Diagram

The database utilizes **MySQL**. Soft deletion is implemented using a `deleted` boolean flag rather than physically removing records from the database.

### ER Diagram

```mermaid
erDiagram
    DEPARTMENT {
        bigint id PK
        string name
        string code
        boolean deleted
        datetime createdAt
        datetime updatedAt
    }
    
    EMPLOYEE {
        bigint id PK
        string firstName
        string lastName
        string email
        string phone
        string designation
        decimal salary
        date joiningDate
        string status "ACTIVE, INACTIVE, ON_LEAVE"
        boolean deleted
        bigint department_id FK
        datetime createdAt
        datetime updatedAt
    }

    DEPARTMENT ||--o{ EMPLOYEE : "has many"
```

### JPA Relationships
*   **One-to-Many (`@OneToMany`)**: A `Department` can have multiple `Employee`s. This is mapped in the `Department` entity using `mappedBy = "department"`.
*   **Many-to-One (`@ManyToOne`)**: Multiple `Employee`s belong to one `Department`. This is mapped in the `Employee` entity with a `@JoinColumn(name = "department_id")`.
*   **Fetch Type**: The relationship is configured to be `FetchType.LAZY` on the Department side (to prevent loading all employees when fetching a department) and `FetchType.EAGER` (default) on the Employee side.

---

## 4. Flow Diagram & Request Lifecycle

When a client makes a request to view an employee profile or save an employee, the request goes through several layers.

### Request Lifecycle (Save Employee)

```mermaid
sequenceDiagram
    participant Client (Browser)
    participant DispatcherServlet
    participant EmployeeController
    participant EmployeeService
    participant EmployeeRepository
    participant Database

    Client (Browser)->>DispatcherServlet: POST /employees/save (Form Data)
    DispatcherServlet->>EmployeeController: Route Request
    EmployeeController->>EmployeeController: @Valid validation on DTO
    
    alt Validation Fails
        EmployeeController-->>Client (Browser): Return form with errors
    else Validation Passes
        EmployeeController->>EmployeeService: saveEmployee(employeeDto)
        EmployeeService->>EmployeeService: Convert DTO to Entity
        EmployeeService->>EmployeeRepository: save(employeeEntity)
        EmployeeRepository->>Database: INSERT/UPDATE statement
        Database-->>EmployeeRepository: Success
        EmployeeRepository-->>EmployeeService: Saved Entity
        EmployeeService-->>EmployeeController: Saved Entity
        EmployeeController-->>Client (Browser): Redirect /employees with success msg
    end
```

---

## 5. Security Flow

The application uses **Spring Security** for form-based authentication and role-based access control (RBAC).

```mermaid
flowchart TD
    A[Client Request] --> B{Is Route Public?}
    B -- Yes (e.g., /login, /css/**) --> C[Allow Access]
    B -- No --> D{Is User Authenticated?}
    
    D -- No --> E[Redirect to /login]
    E --> F[User enters credentials]
    F --> G{Valid Credentials?}
    G -- No --> E
    G -- Yes --> H[Create SecurityContext]
    H --> I{Has Required Role?}
    
    D -- Yes --> I
    I -- Yes (e.g., ADMIN for delete) --> C
    I -- No (e.g., USER trying to delete) --> J[403 Access Denied]
```

---

## 6. Design Decisions

### Why DTO (Data Transfer Object)?
*   **Security:** Prevents "Mass Assignment" attacks where malicious users could inject values into hidden fields (like setting `isAdmin = true`).
*   **Decoupling:** Separates the database structure (Entity) from the API/View contract. We can change the DB schema without breaking the UI.
*   **Validation:** Validation annotations (`@NotBlank`, `@Email`) are placed on DTOs, keeping the Entity clean and focused purely on persistence.

### Why Service Layer?
*   **Business Logic Isolation:** Keeps the Controller thin (only handling HTTP requests/responses) and the Repository thin (only handling DB queries).
*   **Transaction Management:** The `@Transactional` annotation is placed here. If a service method does multiple DB operations (e.g., deduct money from Account A, add to Account B) and one fails, the entire transaction rolls back.
*   **Reusability:** Business logic can be reused across multiple controllers (e.g., a Web Controller and a REST API Controller can use the same Service).

### Why Repository Layer?
*   **Abstraction:** Spring Data JPA abstracts away boilerplate JDBC and Hibernate code.
*   **Dynamic Queries:** Features like query derivation (`findByEmailAndDeletedFalse`) allow for complex queries without writing SQL.
*   **Swappability:** If we decide to move from MySQL to PostgreSQL, the repository interfaces remain largely untouched.

---

## 7. Spring Boot Concepts Utilized

*   **Dependency Injection (IoC):** Using `@Autowired` (or constructor injection) to manage object lifecycles and dependencies.
*   **Auto-Configuration:** Spring Boot automatically configures beans based on classpath dependencies (e.g., auto-configuring `DataSource` because MySQL driver is present).
*   **Spring MVC:** Using `@Controller`, `@GetMapping`, `@PostMapping`, and `Model` to handle web requests and pass data to views.
*   **Global Exception Handling:** Using `@ControllerAdvice` to intercept exceptions globally and return standardized error pages or messages.

---

## 8. Hibernate & JPA Concepts Utilized

*   **Entity Mapping:** Mapping Java POJOs to database tables using `@Entity`, `@Table`, `@Id`, `@GeneratedValue`.
*   **Soft Deletion:** Instead of `repository.delete()`, we use a boolean flag (`@Column(name = "deleted")`). Our repositories use custom queries (e.g., `findAllByDeletedFalse()`) to hide soft-deleted records.
*   **Auditing:** While we manually set `createdAt` and `updatedAt`, Hibernate provides mechanisms like `@CreationTimestamp` and `@UpdateTimestamp` to manage these automatically.
*   **Lazy Loading:** Ensuring that related entities (like a Department's Employees) are only fetched from the database when explicitly requested in the code, improving performance.
