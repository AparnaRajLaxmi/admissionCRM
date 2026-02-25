package com.admissioncrm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.admissioncrm.entity.Applicant;
import com.admissioncrm.entity.enums.*;

public interface ApplicantRepository extends JpaRepository<Applicant, Long> {
	Long countByAdmissionStatus(AdmissionStatus status);
	Long countByDocumentStatus(DocumentStatus status);
	Long countByFeeStatus(FeeStatus status);
}