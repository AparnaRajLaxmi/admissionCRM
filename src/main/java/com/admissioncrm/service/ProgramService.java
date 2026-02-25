package com.admissioncrm.service;

import org.springframework.stereotype.Service;

import com.admissioncrm.entity.Program;
import com.admissioncrm.entity.Department;
import com.admissioncrm.repository.ProgramRepository;
import com.admissioncrm.repository.DepartmentRepository;

@Service
public class ProgramService {

    private final ProgramRepository programRepository;
    private final DepartmentRepository departmentRepository;

    public ProgramService(ProgramRepository programRepository,
                          DepartmentRepository departmentRepository) {
        this.programRepository = programRepository;
        this.departmentRepository = departmentRepository;
    }

    public Program createProgram(Program program) {

        // Step 1: Get department id from request
        Long departmentId = program.getDepartment().getId();

        // Step 2: Validate department exists
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        // Step 3: Set actual department object
        program.setDepartment(department);

        // Step 4: Save program
        return programRepository.save(program);
    }
}