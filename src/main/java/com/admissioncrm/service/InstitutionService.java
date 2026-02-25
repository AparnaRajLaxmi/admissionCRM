package com.admissioncrm.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.admissioncrm.entity.Institution;
import com.admissioncrm.repository.InstitutionRepository;

@Service
public class InstitutionService {

    private final InstitutionRepository institutionRepository;

    public InstitutionService(InstitutionRepository institutionRepository) {
        this.institutionRepository = institutionRepository;
    }

    public Institution createInstitution(Institution institution) {
        return institutionRepository.save(institution);
    }

    public List<Institution> getAllInstitutions() {
        return institutionRepository.findAll();
    }
}