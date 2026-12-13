# 📦 Package: com.example.employeemanagement.dto

## 📌 Purpose
Contains Data Transfer Objects (DTOs) used to transport data between the client (web forms / JSON requests) and the application's service layer.

---

## 📄 Component Analysis

### 1. `EmployeeDTO.java`
- **Why it exists**: Encapsulates employee input data without exposing internal JPA entity state or database mapping annotations. Holds validation constraints.
- **Annotations**:
  - `@NotBlank(message = "...")`: Rejects null, empty, or whitespace-only strings.
  - `@Email(message = "...")`: Validates email structure.
  - `@Positive(message = "...")`: Validates numeric salary > 0.
  - `@Pattern(regexp = "...")`: Enforces regex formatting for phone numbers.
  - `@DateTimeFormat(pattern = "yyyy-MM-dd")`: Formats dates coming from HTML `<input type="date">`.

### 2. `DepartmentDTO.java` & `UserRegistrationDTO.java`
- **Why they exist**: `DepartmentDTO` transfers department records and computed staff counts. `UserRegistrationDTO` validates new user registration requests and password confirmation matching.

---

## 💡 Top Interview Questions & Best Practices
- **Q**: Why should you use DTOs instead of passing JPA Entities directly to the view layer?
  - **A**: 
    1. **Security**: Prevents Mass Assignment / Over-Posting attacks.
    2. **Decoupling**: UI changes don't break database schemas.
    3. **Performance**: Avoids triggering LazyInitializationException or cyclic JSON serialization issues.
- **Common Pitfall**: Omitting validation annotations on DTOs, allowing invalid or malformed data into the business layer.
