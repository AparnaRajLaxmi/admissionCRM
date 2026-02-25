package com.admissioncrm.service;

import org.springframework.stereotype.Service;
import com.admissioncrm.entity.Department;
import com.admissioncrm.entity.Campus;
import com.admissioncrm.repository.DepartmentRepository;
import com.admissioncrm.repository.CampusRepository;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final CampusRepository campusRepository;

    public DepartmentService(DepartmentRepository departmentRepository,
                             CampusRepository campusRepository) {
        this.departmentRepository = departmentRepository;
        this.campusRepository = campusRepository;
    }

    public Department createDepartment(Department department) {

        Long campusId = department.getCampus().getId();

        Campus campus = campusRepository.findById(campusId)
                .orElseThrow(() -> new RuntimeException("Campus not found"));

        department.setCampus(campus);

        return departmentRepository.save(department);
    }
}