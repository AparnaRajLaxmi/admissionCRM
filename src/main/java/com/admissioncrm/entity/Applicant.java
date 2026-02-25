package com.admissioncrm.entity;

import com.admissioncrm.entity.enums.*;

import jakarta.persistence.*;

@Entity
public class Applicant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String category;        
    private String entryType;     
  
    @Enumerated(EnumType.STRING)
    private QuotaType quotaType;
    
    @Enumerated(EnumType.STRING)
    private DocumentStatus documentStatus;
    
    @Enumerated(EnumType.STRING)
    private FeeStatus feeStatus;
    
    @Enumerated(EnumType.STRING)
    private AdmissionStatus admissionStatus;
    private Double marks;


    @ManyToOne
    @JoinColumn(name = "program_id", nullable = false)
    private Program program;

    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getEntryType() { return entryType; }
    public void setEntryType(String entryType) { this.entryType = entryType; }

    public QuotaType getQuotaType() { return quotaType; }
    public void setQuotaType(QuotaType quotaType) { this.quotaType = quotaType; }

    public Double getMarks() { return marks; }
    public void setMarks(Double marks) { this.marks = marks; }

    public DocumentStatus getDocumentStatus() { return documentStatus; }
    public void setDocumentStatus(DocumentStatus documentStatus) { this.documentStatus = documentStatus; }

    public FeeStatus getFeeStatus() { return feeStatus; }
    public void setFeeStatus(FeeStatus feeStatus) { this.feeStatus = feeStatus; }

    public AdmissionStatus getAdmissionStatus() { return admissionStatus; }
    public void setAdmissionStatus(AdmissionStatus admissionStatus) { this.admissionStatus = admissionStatus; }

    public Program getProgram() { return program; }
    public void setProgram(Program program) { this.program = program; }
}