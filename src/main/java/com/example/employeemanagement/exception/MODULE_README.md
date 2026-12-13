# 📦 Package: com.example.employeemanagement.exception

## 📌 Purpose
Contains custom exception definitions and global exception handlers for centralized error processing across the web application and REST APIs.

---

## 📄 Component Analysis

### 1. `GlobalExceptionHandler.java`
- **Why it exists**: Intercepts unhandled exceptions across all controllers and transforms them into friendly HTML error pages (`404.html`, `500.html`) for web users, or structured JSON error responses for REST API callers.
- **Annotations**:
  - `@ControllerAdvice`: Applies advice globally across controllers.
  - `@ExceptionHandler(ResourceNotFoundException.class)`: Directs target exception types to specific handling methods.

### 2. `ResourceNotFoundException.java` & `DuplicateResourceException.java`
- **Why they exist**: Custom runtime exceptions representing missing entities (HTTP 404) or duplicate records like conflicting emails/department names (HTTP 409).
- **Annotations**:
  - `@ResponseStatus(HttpStatus.NOT_FOUND)` / `@ResponseStatus(HttpStatus.CONFLICT)`: Sets default HTTP status codes.

---

## 💡 Top Interview Questions & Best Practices
- **Q**: How does `@ControllerAdvice` distinguish between HTML requests and REST API requests?
  - **A**: By checking request URI prefixes (`/api/`) or inspecting the `Accept` request header (`application/json` vs `text/html`).
- **Best Practice**: Never expose raw database stack traces to end-users for security reasons (prevents SQL error information disclosure).
