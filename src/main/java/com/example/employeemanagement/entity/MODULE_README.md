# 📦 Package: com.example.employeemanagement.entity

## 📌 Purpose
Contains JPA (Java Persistence API) Entity classes mapping Java domain objects to MySQL database tables using Hibernate ORM.

---

## 📄 Component Analysis

### 1. `Employee.java`
- **Why it exists**: Maps to the `employees` MySQL table. Stores personnel records including name, email, phone, designation, salary, joining date, status, and soft delete state (`deleted`).
- **Annotations**:
  - `@Entity`: Declares class as a persistent JPA Entity.
  - `@Table(name = "employees")`: Maps entity to database table.
  - `@Id` & `@GeneratedValue(strategy = GenerationType.IDENTITY)`: Primary key generation.
  - `@Column`: Column definitions (`nullable = false`, `unique = true`, `precision = 12`, `scale = 2`).
  - `@ManyToOne(fetch = FetchType.EAGER)` & `@JoinColumn(name = "department_id")`: Defines foreign key reference to `Department`.

### 2. `Department.java`
- **Why it exists**: Maps to the `departments` table. Has a `@OneToMany` association mapped by `department` in `Employee`.

### 3. `User.java` & `Role.java`
- **Why they exist**: Map to `users`, `roles`, and join table `user_roles` for Spring Security authentication.

---

## 💡 Top Interview Questions & Best Practices
- **Q**: What is the difference between `CascadeType.REMOVE` and Soft Delete?
  - **A**: `CascadeType.REMOVE` executes physical `DELETE FROM table` queries in SQL. Soft Delete updates a flag (`deleted = true`), preserving data history and compliance audit trails.
- **Q**: What is the difference between `FetchType.LAZY` and `FetchType.EAGER`?
  - **A**: `LAZY` loads child associations only when accessed. `EAGER` fetches child records immediately via JOIN query.
- **Common Pitfall**: Using `CascadeType.ALL` indiscriminately, which can accidentally delete parent entities when a child is deleted.
