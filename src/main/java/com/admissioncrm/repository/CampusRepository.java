package com.admissioncrm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.admissioncrm.entity.Campus;

public interface CampusRepository extends JpaRepository<Campus, Long> {
}