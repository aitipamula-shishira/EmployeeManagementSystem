# Employee Management System

A Spring Boot application for managing employee records and departments through a web dashboard and a REST API.

## Features

- Search employees by keyword, filter by department, sort results and page through the directory.
- View employee details and department lists. Administrators can create, edit and delete records.
- Register and sign in with Spring Security. Passwords are hashed with BCrypt.
- Explore employee endpoints in Swagger UI. The API supports GET and POST at `/api/v1/employees` and GET, PUT and DELETE at `/api/v1/employees/{id}`. Writes require administrator access.

## Run locally

Use JDK 21, Maven 3.9 and MySQL 8. Create an empty database named `employee_db` and a dedicated MySQL account with schema and data permissions limited to that database. Hibernate updates the schema on startup.

Clone the project and set these variables in Bash. The password prompts hide input and keep it out of shell history. Choose distinct passwords for the two application accounts.

```bash
git clone https://github.com/aitipamula-shishira/EmployeeManagementSystem.git
cd EmployeeManagementSystem
export DB_URL='jdbc:mysql://localhost:3306/employee_db?serverTimezone=UTC'
read -rp 'MySQL username: ' DB_USERNAME
read -rsp 'MySQL password: ' DB_PASSWORD && echo
read -rsp 'Initial admin password: ' ADMIN_PASSWORD && echo
read -rsp 'Initial user password: ' USER_PASSWORD && echo
export DB_USERNAME DB_PASSWORD ADMIN_PASSWORD USER_PASSWORD
mvn spring-boot:run
```

Open [the login page](http://localhost:8081/login). When the user table is empty, the initializer creates **admin** and **user** with the supplied passwords. Changing these variables later does not reset existing accounts. The initializer also seeds sample departments and employees.

[Swagger UI](http://localhost:8081/swagger-ui.html) and the [OpenAPI specification](http://localhost:8081/v3/api-docs) are public by default. The API excludes CSRF checks. Review these settings and sample data initialization before deployment.

## Implementation

Spring Boot 3.3.2 connects Spring MVC, Spring Security, Bean Validation and Spring Data JPA with Hibernate and MySQL. Thymeleaf renders the interface with Bootstrap 5, custom CSS and JavaScript. Springdoc generates the API documentation.

| Path | Purpose |
| --- | --- |
| `src/main/java/com/example/employeemanagement/` | Application entry point, controllers, services, repositories, entities, DTOs, security, configuration and exception handling |
| `src/main/resources/templates/` | Thymeleaf views and shared layout |
| `src/main/resources/static/` | Styles and browser scripts |
| `src/main/resources/application.properties` | Database bindings, server port and framework settings |
| `src/test/java/` | JUnit placeholder |
| `pom.xml` | Maven dependencies and build configuration |

Run `mvn clean test` to compile and execute the test suite. The current test has no assertions. For a manual check, sign in as admin, create a department and employee, then sign in as user and verify that you can find the employee and cannot open the edit form.
