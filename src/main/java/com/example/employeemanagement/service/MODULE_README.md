# 📦 Package: com.example.employeemanagement.service

## 📌 Purpose
Contains Service Interfaces and Implementation classes that encapsulate business logic, transaction boundaries (`@Transactional`), entity-DTO mappings, and soft delete rules.

---

## 📄 Component Analysis

### 1. `EmployeeServiceImpl.java` (Implements `EmployeeService`)
- **Why it exists**: Implements core employee management operations including paginated search, salary statistics calculation, duplicate email checks, and soft deletion (`deleted = true`).
- **Annotations**:
  - `@Service`: Marks class as a Spring Service component.
  - `@Transactional`: Wraps write operations (create, update, delete) in database transactions.
  - `@Transactional(readOnly = true)`: Applied to getter/search methods to optimize database locks and performance.
  - `@Autowired`: Constructor injection for `EmployeeRepository` and `DepartmentRepository`.

### 2. `DepartmentServiceImpl.java` (Implements `DepartmentService`)
- **Why it exists**: Manages department CRUD operations, uniqueness constraints on department names/codes, and soft deletion validation (verifying zero active assigned staff before deletion).

### 3. `UserServiceImpl.java` (Implements `UserService`)
- **Why it exists**: Handles user registration, BCrypt password hashing, role assignment (`ROLE_EMPLOYEE` / `ROLE_ADMIN`), and duplicate username/email checks.

---

## 💡 Top Interview Questions & Best Practices

- **Q**: Why is it best practice to code against Service Interfaces (`EmployeeService`) rather than concrete classes (`EmployeeServiceImpl`)?
  - **A**: 
    1. **Decoupling**: Allows swapping implementation classes without modifying dependent controllers.
    2. **AOP & Proxying**: Facilitates Spring AOP proxy generation for `@Transactional` and security aspects.
    3. **Testing**: Makes mocking services straightforward in controller unit tests.

- **Q**: What is the difference between `@Transactional` at the class level versus method level?
  - **A**: Class-level `@Transactional` sets the default transaction configuration for all public methods in the class. Method-level `@Transactional` overrides class-level defaults for specific methods (e.g. setting `readOnly = true`).

- **Common Beginner Mistakes**: Calling a `@Transactional` method from within the same class via `this.method()`, which bypasses the Spring AOP proxy and disables transaction management!
