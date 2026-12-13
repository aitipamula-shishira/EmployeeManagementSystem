package com.example.employeemanagement.controller;

import com.example.employeemanagement.dto.DepartmentDTO;
import com.example.employeemanagement.dto.EmployeeDTO;
import com.example.employeemanagement.service.DepartmentService;
import com.example.employeemanagement.service.EmployeeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
public class HomeController {

    private final EmployeeService employeeService;
    private final DepartmentService departmentService;

    public HomeController(EmployeeService employeeService, DepartmentService departmentService) {
        this.employeeService = employeeService;
        this.departmentService = departmentService;
    }

    @GetMapping("/")
    public String root() {
        return "redirect:/dashboard";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        List<DepartmentDTO> departments = departmentService.getAllDepartments();
        List<EmployeeDTO> allEmployees = employeeService.getAllEmployees();

        model.addAttribute("totalEmployees", employeeService.countEmployees());
        model.addAttribute("totalDepartments", departmentService.countDepartments());
        model.addAttribute("averageSalary", employeeService.getAverageSalary());
        model.addAttribute("departments", departments);
        model.addAttribute("recentEmployees", allEmployees.stream().limit(5).toList());

        // Chart Data Preparation
        List<String> deptNames = departments.stream().map(DepartmentDTO::getName).collect(Collectors.toList());
        List<Integer> deptCounts = departments.stream().map(DepartmentDTO::getEmployeeCount).collect(Collectors.toList());

        Map<String, Long> statusCounts = allEmployees.stream()
                .collect(Collectors.groupingBy(EmployeeDTO::getStatus, Collectors.counting()));

        List<String> statusLabels = List.of("ACTIVE", "ON_LEAVE", "INACTIVE");
        List<Long> statusData = statusLabels.stream()
                .map(status -> statusCounts.getOrDefault(status, 0L))
                .collect(Collectors.toList());

        model.addAttribute("deptChartLabels", deptNames);
        model.addAttribute("deptChartData", deptCounts);
        model.addAttribute("statusChartLabels", statusLabels);
        model.addAttribute("statusChartData", statusData);

        return "dashboard";
    }
}
