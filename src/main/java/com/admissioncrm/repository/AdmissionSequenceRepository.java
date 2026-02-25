package com.admissioncrm.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import jakarta.persistence.LockModeType;
import com.admissioncrm.entity.AdmissionSequence;
import com.admissioncrm.entity.enums.*;

public interface AdmissionSequenceRepository extends JpaRepository<AdmissionSequence, Long> {

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("SELECT s FROM AdmissionSequence s WHERE s.program.id = :programId AND s.quotaType = :quotaType")
	AdmissionSequence findForUpdate(@Param("programId") Long programId,
	                                @Param("quotaType") QuotaType quotaType);
}