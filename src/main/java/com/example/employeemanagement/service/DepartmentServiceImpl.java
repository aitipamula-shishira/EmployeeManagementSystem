package com.example.employeemanagement.service;

import com.example.employeemanagement.dto.DepartmentDTO;
import com.example.employeemanagement.entity.Department;
import com.example.employeemanagement.exception.DuplicateResourceException;
import com.example.employeemanagement.exception.ResourceNotFoundException;
import com.example.employeemanagement.repository.DepartmentRepository;
import com.example.employeemanagement.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;

    @Autowired
    public DepartmentServiceImpl(DepartmentRepository departmentRepository, EmployeeRepository employeeRepository) {
        this.departmentRepository = departmentRepository;
        this.employeeRepository = employeeRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<DepartmentDTO> getAllDepartments() {
        return departmentRepository.findByDeletedFalse().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public DepartmentDTO getDepartmentById(Long id) {
        Department department = departmentRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department", "id", id));
        return convertToDTO(department);
    }

    @Override
    public DepartmentDTO createDepartment(DepartmentDTO dto) {
        if (departmentRepository.existsByNameAndDeletedFalse(dto.getName())) {
            throw new DuplicateResourceException("Department with name '" + dto.getName() + "' already exists");
        }
        if (departmentRepository.existsByCodeAndDeletedFalse(dto.getCode())) {
            throw new DuplicateResourceException("Department with code '" + dto.getCode() + "' already exists");
        }

        Department department = new Department(dto.getName(), dto.getCode(), dto.getDescription());
        Department saved = departmentRepository.save(department);
        return convertToDTO(saved);
    }

    @Override
    public DepartmentDTO updateDepartment(Long id, DepartmentDTO dto) {
        Department existing = departmentRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department", "id", id));

        if (!existing.getName().equalsIgnoreCase(dto.getName()) && departmentRepository.existsByNameAndDeletedFalse(dto.getName())) {
            throw new DuplicateResourceException("Department with name '" + dto.getName() + "' already exists");
        }

        if (!existing.getCode().equalsIgnoreCase(dto.getCode()) && departmentRepository.existsByCodeAndDeletedFalse(dto.getCode())) {
            throw new DuplicateResourceException("Department with code '" + dto.getCode() + "' already exists");
        }

        existing.setName(dto.getName());
        existing.setCode(dto.getCode());
        existing.setDescription(dto.getDescription());

        Department updated = departmentRepository.save(existing);
        return convertToDTO(updated);
    }

    @Override
    public void deleteDepartment(Long id) {
        Department department = departmentRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department", "id", id));

        long employeeCount = employeeRepository.countByDepartmentIdAndDeletedFalse(id);
        if (employeeCount > 0) {
            throw new IllegalStateException("Cannot delete department because it has " + employeeCount + " assigned active employees.");
        }

        // Soft Delete
        department.setDeleted(true);
        departmentRepository.save(department);
    }

    @Override
    @Transactional(readOnly = true)
    public long countDepartments() {
        return departmentRepository.countByDeletedFalse();
    }

    private DepartmentDTO convertToDTO(Department department) {
        DepartmentDTO dto = new DepartmentDTO();
        dto.setId(department.getId());
        dto.setName(department.getName());
        dto.setCode(department.getCode());
        dto.setDescription(department.getDescription());
        dto.setEmployeeCount((int) employeeRepository.countByDepartmentIdAndDeletedFalse(department.getId()));
        return dto;
    }
}
