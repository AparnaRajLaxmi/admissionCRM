package com.admissioncrm.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

import com.admissioncrm.entity.*;
import com.admissioncrm.entity.enums.*;
import com.admissioncrm.repository.*;
import com.admissioncrm.exception.BusinessException;

@Service
public class AdmissionService {

    private final ApplicantRepository applicantRepository;
    private final AdmissionRepository admissionRepository;
    private final AdmissionSequenceRepository sequenceRepository;

    public AdmissionService(ApplicantRepository applicantRepository,
                            AdmissionRepository admissionRepository,
                            AdmissionSequenceRepository sequenceRepository) {
        this.applicantRepository = applicantRepository;
        this.admissionRepository = admissionRepository;
        this.sequenceRepository = sequenceRepository;
    }

    @Transactional
    public Admission confirmAdmission(Long applicantId) {

        Applicant applicant = applicantRepository.findById(applicantId)
                .orElseThrow(() -> new BusinessException("Applicant not found"));

        if (applicant.getAdmissionStatus() != AdmissionStatus.ALLOCATED)
            throw new BusinessException("Seat not allocated");

        if (applicant.getFeeStatus() != FeeStatus.PAID)
            throw new BusinessException("Fee not paid");

        if (applicant.getDocumentStatus() != DocumentStatus.VERIFIED)
            throw new BusinessException("Documents not verified");

        if (admissionRepository.existsByApplicant(applicant))
            throw new BusinessException("Admission already confirmed");

        QuotaType quota = applicant.getQuotaType();
        Long programId = applicant.getProgram().getId();

        AdmissionSequence sequence =
                sequenceRepository.findForUpdate(programId, quota);

        if (sequence == null) {
            sequence = new AdmissionSequence();
            sequence.setProgram(applicant.getProgram());
            sequence.setQuotaType(quota);
            sequence.setLastNumber(0);
        }

        sequence.setLastNumber(sequence.getLastNumber() + 1);
        int runningNumber = sequence.getLastNumber();

        sequenceRepository.save(sequence);

        String formattedNumber = String.format("%04d", runningNumber);

        Program program = applicant.getProgram();

        String admissionNumber =
                "INST/" +
                program.getAcademicYear() + "/" +
                program.getCourseType() + "/" +
                program.getName() + "/" +
                quota.name() + "/" +
                formattedNumber;

        Admission admission = new Admission();
        admission.setApplicant(applicant);
        admission.setAdmissionNumber(admissionNumber);
        admission.setConfirmedAt(LocalDateTime.now());

        applicant.setAdmissionStatus(AdmissionStatus.CONFIRMED);

        return admissionRepository.save(admission);
    }
}