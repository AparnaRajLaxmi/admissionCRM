package com.admissioncrm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.admissioncrm.entity.Program;

public interface ProgramRepository extends JpaRepository<Program, Long> {
}