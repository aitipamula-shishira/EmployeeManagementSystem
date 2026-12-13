package com.example.employeemanagement.config;

import com.example.employeemanagement.entity.Department;
import com.example.employeemanagement.entity.Employee;
import com.example.employeemanagement.entity.Role;
import com.example.employeemanagement.entity.User;
import com.example.employeemanagement.repository.DepartmentRepository;
import com.example.employeemanagement.repository.EmployeeRepository;
import com.example.employeemanagement.repository.RoleRepository;
import com.example.employeemanagement.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(RoleRepository roleRepository,
                           UserRepository userRepository,
                           DepartmentRepository departmentRepository,
                           EmployeeRepository employeeRepository,
                           PasswordEncoder passwordEncoder) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.departmentRepository = departmentRepository;
        this.employeeRepository = employeeRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        log.info("Checking and initializing database seed data...");

        // 1. Create Roles
        Role adminRole = roleRepository.findByName("ROLE_ADMIN")
                .orElseGet(() -> roleRepository.save(new Role("ROLE_ADMIN")));
        Role employeeRole = roleRepository.findByName("ROLE_EMPLOYEE")
                .orElseGet(() -> roleRepository.save(new Role("ROLE_EMPLOYEE")));

        // 2. Create Default Users if empty
        if (userRepository.count() == 0) {
            Set<Role> adminRoles = new HashSet<>();
            adminRoles.add(adminRole);
            adminRoles.add(employeeRole);

            User adminUser = new User(
                    "admin",
                    passwordEncoder.encode(requiredPassword("ADMIN_PASSWORD")),
                    "admin@company.com",
                    "System Administrator",
                    true,
                    adminRoles
            );
            userRepository.save(adminUser);

            Set<Role> userRoles = new HashSet<>();
            userRoles.add(employeeRole);

            User normalUser = new User(
                    "user",
                    passwordEncoder.encode(requiredPassword("USER_PASSWORD")),
                    "user@company.com",
                    "John Staff User",
                    true,
                    userRoles
            );
            userRepository.save(normalUser);
            log.info("Created initial accounts.");
        }

        // 3. Create Sample Departments if empty
        if (departmentRepository.count() == 0) {
            Department eng = departmentRepository.save(new Department("Engineering", "ENG", "Software design, development, and IT infrastructure"));
            Department hr = departmentRepository.save(new Department("Human Resources", "HR", "Talent acquisition, employee relations, and HR policies"));
            Department fin = departmentRepository.save(new Department("Finance", "FIN", "Financial planning, accounting, and payroll management"));
            Department mkt = departmentRepository.save(new Department("Marketing", "MKT", "Brand strategy, digital marketing, and public relations"));
            Department ops = departmentRepository.save(new Department("Operations", "OPS", "Supply chain, logistics, and process optimization"));
            log.info("Created 5 sample departments");

            // 4. Create Sample Employees if empty
            if (employeeRepository.count() == 0) {
                employeeRepository.save(new Employee("Alice", "Smith", "alice.smith@company.com", "+1-555-0101", "Senior Software Engineer", new BigDecimal("95000.00"), LocalDate.of(2022, 3, 15), "ACTIVE", eng));
                employeeRepository.save(new Employee("Bob", "Johnson", "bob.johnson@company.com", "+1-555-0102", "DevOps Specialist", new BigDecimal("88000.00"), LocalDate.of(2023, 1, 10), "ACTIVE", eng));
                employeeRepository.save(new Employee("Carol", "Williams", "carol.williams@company.com", "+1-555-0103", "HR Manager", new BigDecimal("78000.00"), LocalDate.of(2021, 6, 1), "ACTIVE", hr));
                employeeRepository.save(new Employee("David", "Brown", "david.brown@company.com", "+1-555-0104", "Financial Analyst", new BigDecimal("82000.00"), LocalDate.of(2022, 9, 20), "ACTIVE", fin));
                employeeRepository.save(new Employee("Emma", "Davis", "emma.davis@company.com", "+1-555-0105", "Marketing Lead", new BigDecimal("75000.00"), LocalDate.of(2023, 4, 5), "ACTIVE", mkt));
                log.info("Created 5 sample employees");
            }
        }
    }

    private static String requiredPassword(String name) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Set " + name + " to initialize accounts");
        }
        return value;
    }
}
