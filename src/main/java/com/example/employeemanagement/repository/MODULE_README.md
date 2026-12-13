# 📦 Package: com.example.employeemanagement.repository

## 📌 Purpose
Contains Spring Data JPA repository interfaces for database access and querying.

---

## 📄 Component Analysis

### 1. `EmployeeRepository.java`
- **Why it exists**: Provides data access for `Employee` entities. Defines custom JPQL search methods with `Pageable` support filtering out soft-deleted records (`e.deleted = false`).
- **Annotations**:
  - `@Repository`: Indicates component is a DAO repository.
  - `@Query`: Custom JPQL query for multi-field search and department filtering.
  - `@Param`: Binds method arguments to named JPQL parameters.

### 2. `DepartmentRepository.java`, `UserRepository.java`, `RoleRepository.java`
- **Why they exist**: Provide CRUD and finder queries (`findByDeletedFalse()`, `existsByNameAndDeletedFalse()`, `findByUsername()`).

---

## 💡 Top Interview Questions & Best Practices
- **Q**: How does Spring Data JPA generate SQL queries from method names like `findByDeletedFalse()`?
  - **A**: Spring Data parses the method name keywords (`findBy`, `Deleted`, `False`), creates a Property Path AST, and dynamically generates the target SQL at startup.
- **Best Practice**: Use `Pageable` parameters for large datasets to enforce server-side limit and offset pagination.
