package com.admissioncrm.entity;

import jakarta.persistence.*;

@Entity
public class Campus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // Many campuses belong to one institution
    @ManyToOne
    @JoinColumn(name = "institution_id", nullable = false)
    private Institution institution;

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Institution getInstitution() {
        return institution;
    }

    public void setInstitution(Institution institution) {
        this.institution = institution;
    }
}