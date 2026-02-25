package com.admissioncrm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.admissioncrm.entity.*;

public interface AdmissionRepository extends JpaRepository<Admission, Long> {
    boolean existsByApplicant(Applicant applicant);
}