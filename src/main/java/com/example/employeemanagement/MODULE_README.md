# 📦 Package: com.example.employeemanagement (Root Application Package)

## 📌 Purpose
This is the main root package of the Employee Management System. It contains the primary entry point for launching the Spring Boot 3 application.

---

## 📄 Component Analysis: `EmployeeManagementApplication.java`

### 1. Why this class exists
`EmployeeManagementApplication` serves as the bootstrap class for the entire application. It executes `SpringApplication.run(...)`, which boots up the embedded Tomcat web server, initializes the Spring ApplicationContext container, scans for beans, and sets up auto-configurations.

### 2. Annotation Breakdown
- `@SpringBootApplication`: Meta-annotation combining three core Spring Boot annotations:
  - `@SpringBootConfiguration`: Declares this class as a source of bean definitions.
  - `@EnableAutoConfiguration`: Tells Spring Boot to start adding beans based on classpath settings (e.g. configuring Tomcat, Hibernate, Security automatically).
  - `@ComponentScan`: Enables component scanning in `com.example.employeemanagement` and all sub-packages (`config`, `controller`, `service`, `repository`, `security`, `exception`).

### 3. How a request reaches this class
This class is the entry point executed by the JVM (`main` method). It creates the Spring Container that listens on port `8080` for incoming HTTP requests.

### 4. Connections with other classes
Triggers component scanning for all packages in the application.

### 5. Top Interview Questions
- **Q**: What does `@SpringBootApplication` do under the hood?
  - **A**: It is a composite annotation combining `@SpringBootConfiguration`, `@EnableAutoConfiguration`, and `@ComponentScan`.
- **Q**: How does Spring Boot decide which embedded server to run?
  - **A**: If `spring-boot-starter-web` is on the classpath, it defaults to embedded Apache Tomcat.

### 6. Best Practices
Keep this class directly in the root base package so component scanning automatically scans all child packages.

### 7. Common Beginner Mistakes
Placing `EmployeeManagementApplication` inside a sub-package (e.g. `com.example.employeemanagement.controller`), which prevents Spring from discovering beans located in sibling packages.
