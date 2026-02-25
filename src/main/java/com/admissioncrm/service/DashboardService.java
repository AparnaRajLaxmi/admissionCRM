package com.admissioncrm.service;

import org.springframework.stereotype.Service;
import java.util.List;

import com.admissioncrm.dto.DashboardResponse;
import com.admissioncrm.entity.SeatMatrix;
import com.admissioncrm.entity.enums.*;
import com.admissioncrm.repository.SeatMatrixRepository;
import com.admissioncrm.repository.ApplicantRepository;

@Service
public class DashboardService {

    private final SeatMatrixRepository seatMatrixRepository;
    private final ApplicantRepository applicantRepository;

    public DashboardService(SeatMatrixRepository seatMatrixRepository,
                            ApplicantRepository applicantRepository) {
        this.seatMatrixRepository = seatMatrixRepository;
        this.applicantRepository = applicantRepository;
    }

    public DashboardResponse getDashboard() {

        DashboardResponse response = new DashboardResponse();

        List<SeatMatrix> seatMatrices = seatMatrixRepository.findAll();

        int totalIntake = 0;
        int kcet = 0, comedk = 0, management = 0;

        for (SeatMatrix s : seatMatrices) {
            totalIntake += s.getTotalIntake();
            kcet += s.getKcetFilled();
            comedk += s.getComedkFilled();
            management += s.getManagementFilled();
        }

        response.setTotalIntake(totalIntake);
        response.setKcetFilled(kcet);
        response.setComedkFilled(comedk);
        response.setManagementFilled(management);

        Long allocated =
                applicantRepository.countByAdmissionStatus(AdmissionStatus.ALLOCATED);

        Long confirmed =
                applicantRepository.countByAdmissionStatus(AdmissionStatus.CONFIRMED);

        Long pendingDocs =
                applicantRepository.countByDocumentStatus(DocumentStatus.PENDING);

        Long pendingFees =
                applicantRepository.countByFeeStatus(FeeStatus.PENDING);

        response.setTotalAllocated(allocated != null ? allocated.intValue() : 0);
        response.setTotalConfirmed(confirmed != null ? confirmed.intValue() : 0);

        response.setRemainingSeats(totalIntake - (kcet + comedk + management));

        response.setPendingDocuments(pendingDocs != null ? pendingDocs : 0);
        response.setPendingFees(pendingFees != null ? pendingFees : 0);

        return response;
    }
}