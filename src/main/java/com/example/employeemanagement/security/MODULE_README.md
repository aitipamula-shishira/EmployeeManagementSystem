# 📦 Package: com.example.employeemanagement.security

## 📌 Purpose
Contains Spring Security 6 authentication and authorization configurations, user details implementations, and password encoders.

---

## 📄 Component Analysis

### 1. `SecurityConfig.java`
- **Why it exists**: Configures security rules, URL route protection, form-login behavior, logout cleanup, CSRF rules, and BCrypt password encoding.
- **Annotations**:
  - `@Configuration`: Marks class as Spring Bean configuration.
  - `@EnableWebSecurity`: Activates Spring Security web filter chain.
  - `@EnableMethodSecurity`: Enables `@PreAuthorize` annotation security.

### 2. `CustomUserDetailsService.java` & `CustomUserDetails.java`
- **Why they exist**: Bridges database `User` records to Spring Security's `UserDetailsService` and `UserDetails` interface.

---

## 💡 Top Interview Questions & Best Practices
- **Q**: Explain the flow of an authentication request in Spring Security 6.
  - **A**: Request -> `UsernamePasswordAuthenticationFilter` -> `AuthenticationManager` -> `DaoAuthenticationProvider` -> `UserDetailsService.loadUserByUsername()` -> `PasswordEncoder.matches()` -> SecurityContext stored in `SecurityContextHolder`.
- **Best Practice**: Always store passwords using strong hashing algorithms like BCrypt (`BCryptPasswordEncoder`).
