package com.example.employeemanagement.repository;

import com.example.employeemanagement.entity.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    List<Employee> findByDeletedFalse();

    Optional<Employee> findByIdAndDeletedFalse(Long id);

    Optional<Employee> findByEmailAndDeletedFalse(String email);

    boolean existsByEmailAndDeletedFalse(String email);

    List<Employee> findByDepartmentIdAndDeletedFalse(Long departmentId);

    long countByDepartmentIdAndDeletedFalse(Long departmentId);

    long countByDeletedFalse();

    @Query("SELECT e FROM Employee e WHERE e.deleted = false AND " +
           "(:keyword IS NULL OR :keyword = '' OR " +
           " LOWER(e.firstName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           " LOWER(e.lastName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           " LOWER(e.email) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           " LOWER(e.designation) LIKE LOWER(CONCAT('%', :keyword, '%'))) AND " +
           "(:deptId IS NULL OR e.department.id = :deptId)")
    Page<Employee> searchEmployees(@Param("keyword") String keyword, 
                                   @Param("deptId") Long deptId, 
                                   Pageable pageable);
}
