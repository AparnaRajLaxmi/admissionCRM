package com.admissioncrm.repository;

import org.springframework.data.jpa.repository.*;
import jakarta.persistence.LockModeType;

import com.admissioncrm.entity.Program;
import com.admissioncrm.entity.SeatMatrix;

public interface SeatMatrixRepository extends JpaRepository<SeatMatrix, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT s FROM SeatMatrix s WHERE s.program.id = :programId")
    SeatMatrix findByProgramIdForUpdate(Long programId);
    boolean existsByProgram(Program program);
}