package com.admissioncrm.entity;

import jakarta.persistence.*;

@Entity
public class Program {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name; // CSE, ECE

    private String academicYear;
    private String courseType;     // UG / PG
    private String entryType;      // Regular / Lateral
    private String admissionMode;  // Government / Management

    @ManyToOne
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;

    public Long getId() { return id; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getAcademicYear() { return academicYear; }

    public void setAcademicYear(String academicYear) { this.academicYear = academicYear; }

    public String getCourseType() { return courseType; }

    public void setCourseType(String courseType) { this.courseType = courseType; }

    public String getEntryType() { return entryType; }

    public void setEntryType(String entryType) { this.entryType = entryType; }

    public String getAdmissionMode() { return admissionMode; }

    public void setAdmissionMode(String admissionMode) { this.admissionMode = admissionMode; }

    public Department getDepartment() { return department; }

    public void setDepartment(Department department) { this.department = department; }
}