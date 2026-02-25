package com.admissioncrm.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.admissioncrm.entity.Campus;
import com.admissioncrm.entity.Institution;
import com.admissioncrm.repository.CampusRepository;
import com.admissioncrm.repository.InstitutionRepository;

@Service
public class CampusService {

	private final CampusRepository campusRepository;
	private final InstitutionRepository institutionRepository;

	public CampusService(CampusRepository campusRepository,
	                     InstitutionRepository institutionRepository) {
	    this.campusRepository = campusRepository;
	    this.institutionRepository = institutionRepository;
	}

    public Campus createCampus(Campus campus) {

        Long institutionId = campus.getInstitution().getId();

        Institution institution = institutionRepository.findById(institutionId)
                .orElseThrow(() -> new RuntimeException("Institution not found"));

        campus.setInstitution(institution);

        return campusRepository.save(campus);
    }

    public List<Campus> getAll() {
        return campusRepository.findAll();
    }
}