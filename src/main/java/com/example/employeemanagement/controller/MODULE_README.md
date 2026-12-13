# 📦 Package: com.example.employeemanagement.controller

## 📌 Purpose
Contains all Spring MVC Web Controllers and REST API Controllers handling HTTP requests, form binding, view template rendering, and REST responses.

---

## 📄 Component Analysis

### 1. `EmployeeController.java`
- **Why it exists**: Manages HTTP web routing for the Employee Directory view, search filters, pagination, profile view, form display, and save/edit/delete actions.
- **Annotations**:
  - `@Controller`: Marks class as an MVC Controller returning Thymeleaf view template names.
  - `@RequestMapping("/employees")`: Maps base URL endpoint.
  - `@GetMapping`, `@PostMapping`: HTTP method handler shortcuts.
  - `@Valid`: Enables Jakarta Bean Validation on `@ModelAttribute("employee") EmployeeDTO`.
  - `@RequestParam`, `@PathVariable`: Binds query parameters (`?keyword=...`) and path parameters (`/edit/{id}`).
- **Request Flow**: `HTTP GET /employees` -> `SecurityFilter` -> `EmployeeController.listEmployees()` -> `EmployeeService.getPaginatedEmployees()` -> Returns `"employees/list"` -> Thymeleaf Engine renders HTML.
- **Connections**: Injects `EmployeeService` and `DepartmentService`. Returns view models.

### 2. `EmployeeRestController.java`
- **Why it exists**: Exposes RESTful JSON endpoints (`/api/v1/employees`) for external API clients or mobile apps. Integrates Swagger OpenAPI documentation.
- **Annotations**:
  - `@RestController`: `@Controller` + `@ResponseBody`. Automatically serializes Java objects to JSON.
  - `@Tag`, `@Operation`, `@ApiResponse`: Swagger / OpenAPI documentation annotations.

### 3. `DepartmentController.java`
- **Why it exists**: Handles department management views, creating new departments, updating details, and soft deletion.

### 4. `AuthController.java` & `HomeController.java`
- **Why they exist**: `AuthController` handles `/login`, `/register`, and `/access-denied` routes. `HomeController` routes `/` to `/dashboard` and loads KPI metrics for Chart.js.

---

## 💡 Top Interview Questions & Best Practices
- **Q**: What is `BindingResult` and where must it be placed in controller method signatures?
  - **A**: `BindingResult` holds validation error results. It MUST be placed immediately after the `@Valid` annotated parameter.
- **Q**: What is the difference between `Model`, `ModelAndView`, and `RedirectAttributes`?
  - **A**: `Model` carries data to the immediate view template. `RedirectAttributes` carries flash data across HTTP redirects (`redirect:/employees`).
- **Common Pitfall**: Returning an Entity directly from a REST controller instead of a DTO, causing infinite JSON recursion loops due to bidirectional JPA relationships.
