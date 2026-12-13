# 📦 Package: com.example.employeemanagement.config

## 📌 Purpose
Contains application configuration classes and data initialization runners that execute during system startup.

---

## 📄 Component Analysis: `DataInitializer.java`

### 1. Why this class exists
`DataInitializer` implements `CommandLineRunner` to seed essential database records (Security Roles, Admin Account, User Account, Departments, Sample Employees) when the MySQL tables are empty.

### 2. Annotation Breakdown
- `@Component`: Registers this class as a Spring Bean so the Spring container manages its lifecycle.
- `@Transactional`: Wraps the database seeding logic in a single atomic transaction.

### 3. How a request reaches this class
Spring Boot automatically detects all `CommandLineRunner` beans in the ApplicationContext and executes their `run()` methods after the server has initialized.

### 4. Connections with other classes
Injects `RoleRepository`, `UserRepository`, `DepartmentRepository`, `EmployeeRepository`, and `PasswordEncoder`.

### 5. Top Interview Questions
- **Q**: What is the difference between `CommandLineRunner` and `data.sql` scripts?
  - **A**: `data.sql` executes raw SQL scripts before Hibernate ddl-auto updates or after database initialization. `CommandLineRunner` executes programmatic Java logic with full access to Spring Security `PasswordEncoder` and JPA Repositories.

### 6. Best Practices
Always check if records exist before seeding data (`userRepository.count() == 0`) to prevent duplicate key violations on restarts.

### 7. Common Beginner Mistakes
Saving plaintext passwords in seed scripts without passing them through `passwordEncoder.encode()`, causing authentication failures.
