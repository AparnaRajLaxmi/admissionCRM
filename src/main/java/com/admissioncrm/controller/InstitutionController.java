package com.admissioncrm.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.admissioncrm.entity.Institution;
import com.admissioncrm.service.InstitutionService;

@RestController
@RequestMapping("/institutions")
public class InstitutionController {

    private final InstitutionService institutionService;

    public InstitutionController(InstitutionService institutionService) {
        this.institutionService = institutionService;
    }

    @PostMapping
    public Institution create(@RequestBody Institution institution) {

    	System.out.println("Received name: " + institution.getName());
        return institutionService.createInstitution(institution);
    }

    @GetMapping
    public List<Institution> getAll() {
        return institutionService.getAllInstitutions();
    }
}