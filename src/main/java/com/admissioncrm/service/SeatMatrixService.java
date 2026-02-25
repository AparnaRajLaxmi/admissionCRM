package com.admissioncrm.service;

import org.springframework.stereotype.Service;
import com.admissioncrm.entity.SeatMatrix;
import com.admissioncrm.exception.BusinessException;
import com.admissioncrm.entity.Program;
import com.admissioncrm.repository.SeatMatrixRepository;
import org.springframework.transaction.annotation.Transactional;

import com.admissioncrm.repository.ProgramRepository;

@Service
public class SeatMatrixService {

    private final SeatMatrixRepository seatMatrixRepository;
    private final ProgramRepository programRepository;

    public SeatMatrixService(SeatMatrixRepository seatMatrixRepository,
                             ProgramRepository programRepository) {
        this.seatMatrixRepository = seatMatrixRepository;
        this.programRepository = programRepository;
    }

    public SeatMatrix createSeatMatrix(SeatMatrix seatMatrix) {

        // Validate Program Exists
        Long programId = seatMatrix.getProgram().getId();

        Program program = programRepository.findById(programId)
        		.orElseThrow(() -> new BusinessException("Program not found"));
        
        if (seatMatrixRepository.existsByProgram(program)) {
            throw new BusinessException("Seat matrix already exists for this program");
        }

        // Validate quota sum = intake
        int totalQuota = seatMatrix.getKcetQuota()
                + seatMatrix.getComedkQuota()
                + seatMatrix.getManagementQuota();

        if (totalQuota != seatMatrix.getTotalIntake()) {
            throw new BusinessException("Quota sum must equal total intake");
        }

        seatMatrix.setProgram(program);

        return seatMatrixRepository.save(seatMatrix);
    }
    
    @Transactional
    public SeatMatrix updateSeatMatrix(Long id, SeatMatrix updated) {

        SeatMatrix seatMatrix = seatMatrixRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Seat matrix not found"));

        int newIntake = updated.getTotalIntake();
        int newKcet = updated.getKcetQuota();
        int newComedk = updated.getComedkQuota();
        int newManagement = updated.getManagementQuota();

        // Rule 1: Quota total must equal intake
        if (newKcet + newComedk + newManagement != newIntake)
            throw new BusinessException("Quota total must equal intake");

        // Rule 2: New quota cannot be less than already filled
        if (newKcet < seatMatrix.getKcetFilled())
            throw new BusinessException("KCET quota cannot be less than filled seats");

        if (newComedk < seatMatrix.getComedkFilled())
            throw new BusinessException("COMEDK quota cannot be less than filled seats");

        if (newManagement < seatMatrix.getManagementFilled())
            throw new BusinessException("Management quota cannot be less than filled seats");

        // Rule 3: Intake cannot be less than total filled seats
        int totalFilled = seatMatrix.getKcetFilled()
                + seatMatrix.getComedkFilled()
                + seatMatrix.getManagementFilled();

        if (newIntake < totalFilled)
            throw new BusinessException("Intake cannot be less than total filled seats");

        // Update values
        seatMatrix.setTotalIntake(newIntake);
        seatMatrix.setKcetQuota(newKcet);
        seatMatrix.setComedkQuota(newComedk);
        seatMatrix.setManagementQuota(newManagement);

        return seatMatrixRepository.save(seatMatrix);
    }
}