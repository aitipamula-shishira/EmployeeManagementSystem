package com.example.employeemanagement.service;

import com.example.employeemanagement.dto.EmployeeDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;

public interface EmployeeService {
    List<EmployeeDTO> getAllEmployees();
    Page<EmployeeDTO> getPaginatedEmployees(String keyword, Long departmentId, Pageable pageable);
    EmployeeDTO getEmployeeById(Long id);
    EmployeeDTO createEmployee(EmployeeDTO employeeDTO);
    EmployeeDTO updateEmployee(Long id, EmployeeDTO employeeDTO);
    void deleteEmployee(Long id);
    long countEmployees();
    BigDecimal getAverageSalary();
    List<EmployeeDTO> getEmployeesByDepartment(Long departmentId);
}
