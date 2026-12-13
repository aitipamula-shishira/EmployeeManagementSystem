package com.example.employeemanagement.controller;

import com.example.employeemanagement.dto.DepartmentDTO;
import com.example.employeemanagement.exception.DuplicateResourceException;
import com.example.employeemanagement.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @GetMapping
    public String listDepartments(Model model) {
        model.addAttribute("departments", departmentService.getAllDepartments());
        return "departments/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        if (!model.containsAttribute("department")) {
            model.addAttribute("department", new DepartmentDTO());
        }
        model.addAttribute("pageTitle", "Create Department");
        return "departments/form";
    }

    @PostMapping("/save")
    public String saveDepartment(@Valid @ModelAttribute("department") DepartmentDTO departmentDTO,
                                 BindingResult bindingResult,
                                 RedirectAttributes redirectAttributes,
                                 Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", departmentDTO.getId() == null ? "Create Department" : "Edit Department");
            return "departments/form";
        }

        try {
            if (departmentDTO.getId() == null) {
                departmentService.createDepartment(departmentDTO);
                redirectAttributes.addFlashAttribute("successMessage", "Department created successfully!");
            } else {
                departmentService.updateDepartment(departmentDTO.getId(), departmentDTO);
                redirectAttributes.addFlashAttribute("successMessage", "Department updated successfully!");
            }
            return "redirect:/departments";
        } catch (DuplicateResourceException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("pageTitle", departmentDTO.getId() == null ? "Create Department" : "Edit Department");
            return "departments/form";
        }
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        DepartmentDTO departmentDTO = departmentService.getDepartmentById(id);
        model.addAttribute("department", departmentDTO);
        model.addAttribute("pageTitle", "Edit Department");
        return "departments/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteDepartment(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            departmentService.deleteDepartment(id);
            redirectAttributes.addFlashAttribute("successMessage", "Department deleted successfully!");
        } catch (IllegalStateException | IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
        }
        return "redirect:/departments";
    }
}
