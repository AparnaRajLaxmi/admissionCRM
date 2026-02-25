package com.admissioncrm.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.admissioncrm.entity.Applicant;
import com.admissioncrm.entity.Program;
import com.admissioncrm.entity.SeatMatrix;
import com.admissioncrm.entity.enums.*;
import com.admissioncrm.repository.ApplicantRepository;
import com.admissioncrm.repository.ProgramRepository;
import com.admissioncrm.repository.SeatMatrixRepository;
import com.admissioncrm.exception.BusinessException;

@Service
public class ApplicantService {

    private final ApplicantRepository applicantRepository;
    private final ProgramRepository programRepository;
    private final SeatMatrixRepository seatMatrixRepository;

    public ApplicantService(ApplicantRepository applicantRepository,
                            ProgramRepository programRepository,
                            SeatMatrixRepository seatMatrixRepository) {
        this.applicantRepository = applicantRepository;
        this.programRepository = programRepository;
        this.seatMatrixRepository = seatMatrixRepository;
    }

    public Applicant createApplicant(Applicant applicant) {

        Long programId = applicant.getProgram().getId();

        Program program = programRepository.findById(programId)
                .orElseThrow(() -> new BusinessException("Program not found"));

        applicant.setProgram(program);
        applicant.setAdmissionStatus(AdmissionStatus.APPLIED);
        applicant.setDocumentStatus(DocumentStatus.PENDING);
        applicant.setFeeStatus(FeeStatus.PENDING);

        return applicantRepository.save(applicant);
    }

    @Transactional
    public Applicant allocateSeat(Long applicantId) {

        Applicant applicant = applicantRepository.findById(applicantId)
                .orElseThrow(() -> new BusinessException("Applicant not found"));

        if (applicant.getAdmissionStatus() != AdmissionStatus.APPLIED){
            throw new BusinessException("Seat already allocated or confirmed");
        }

        Long programId = applicant.getProgram().getId();

        SeatMatrix seatMatrix = seatMatrixRepository.findByProgramIdForUpdate(programId);

        if (seatMatrix == null) {
            throw new BusinessException("Seat matrix not configured");
        }


        switch (applicant.getQuotaType()) {

        case KCET:
            if (seatMatrix.getKcetFilled() >= seatMatrix.getKcetQuota())
                throw new BusinessException("KCET quota full");
            seatMatrix.setKcetFilled(seatMatrix.getKcetFilled() + 1);
            break;

        case COMEDK:
            if (seatMatrix.getComedkFilled() >= seatMatrix.getComedkQuota())
                throw new BusinessException("COMEDK quota full");
            seatMatrix.setComedkFilled(seatMatrix.getComedkFilled() + 1);
            break;

        case MANAGEMENT:
            if (seatMatrix.getManagementFilled() >= seatMatrix.getManagementQuota())
                throw new BusinessException("Management quota full");
            seatMatrix.setManagementFilled(seatMatrix.getManagementFilled() + 1);
            break;

        default:
            throw new BusinessException("Invalid quota type");
    }

        applicant.setAdmissionStatus(AdmissionStatus.ALLOCATED);

        return applicant;
    }
    
    @Transactional
    public Applicant updateApplicantStatus(Long id, Applicant updated) {

        Applicant applicant = applicantRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Applicant not found"));

        if (updated.getDocumentStatus() != null)
            applicant.setDocumentStatus(updated.getDocumentStatus());

        if (updated.getFeeStatus() != null)
            applicant.setFeeStatus(updated.getFeeStatus());

        return applicantRepository.save(applicant);
    }
}