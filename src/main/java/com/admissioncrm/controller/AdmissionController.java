package com.admissioncrm.controller;

import org.springframework.web.bind.annotation.*;

import com.admissioncrm.entity.Admission;
import com.admissioncrm.service.AdmissionService;

@RestController
@RequestMapping("/admission")
public class AdmissionController {

    private final AdmissionService admissionService;

    public AdmissionController(AdmissionService admissionService) {
        this.admissionService = admissionService;
    }

    @PutMapping("/confirm/{id}")
    public Admission confirm(@PathVariable Long id) {
        return admissionService.confirmAdmission(id);
    }
}