package com.admissioncrm.controller;

import org.springframework.web.bind.annotation.*;

import com.admissioncrm.entity.Applicant;
import com.admissioncrm.service.ApplicantService;

@RestController
@RequestMapping("/applicant")
public class ApplicantController {

    private final ApplicantService applicantService;

    public ApplicantController(ApplicantService applicantService) {
        this.applicantService = applicantService;
    }

    @PostMapping
    public Applicant create(@RequestBody Applicant applicant) {
        return applicantService.createApplicant(applicant);
    }
    @PutMapping("/allocate/{id}")
    public Applicant allocate(@PathVariable Long id) {
        return applicantService.allocateSeat(id);
    }
    
    @PutMapping("/{id}/status")
    public Applicant updateStatus(@PathVariable Long id,
                                  @RequestBody Applicant updated) {
        return applicantService.updateApplicantStatus(id, updated);
    }
}