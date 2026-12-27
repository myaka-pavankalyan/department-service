package com.example.department_service.controller;

import com.example.department_service.entity.Department;
import com.example.department_service.repository.DepartmentRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {


    private final DepartmentRepository repository;

    public DepartmentController(
            DepartmentRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Department saveDepartment(
            @RequestBody Department department) {
        return repository.save(department);
    }

    @GetMapping
    public List<Department> getAllDepartments() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Department getDepartmentById(
            @PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Department not found"));
    }
}
