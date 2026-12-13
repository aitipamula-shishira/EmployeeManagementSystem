package com.example.employeemanagement.repository;

import com.example.employeemanagement.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {
    List<Department> findByDeletedFalse();
    Optional<Department> findByIdAndDeletedFalse(Long id);
    Optional<Department> findByNameAndDeletedFalse(String name);
    Optional<Department> findByCodeAndDeletedFalse(String code);
    boolean existsByNameAndDeletedFalse(String name);
    boolean existsByCodeAndDeletedFalse(String code);
    long countByDeletedFalse();
}
