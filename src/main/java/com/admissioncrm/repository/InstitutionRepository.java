package com.admissioncrm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.admissioncrm.entity.Institution;

public interface InstitutionRepository extends JpaRepository<Institution, Long> {
}