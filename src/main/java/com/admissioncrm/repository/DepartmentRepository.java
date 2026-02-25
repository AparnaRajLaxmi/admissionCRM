package com.admissioncrm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.admissioncrm.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}