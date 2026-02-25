package com.admissioncrm.controller;

import org.springframework.web.bind.annotation.*;
import com.admissioncrm.entity.Department;
import com.admissioncrm.service.DepartmentService;

@RestController
@RequestMapping("/department")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @PostMapping
    public Department create(@RequestBody Department department) {
        return departmentService.createDepartment(department);
    }
}