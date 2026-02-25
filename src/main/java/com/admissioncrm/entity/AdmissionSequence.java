package com.admissioncrm.entity;

import com.admissioncrm.entity.enums.*;

import jakarta.persistence.*;

@Entity
@Table(uniqueConstraints = {
        @UniqueConstraint(columnNames = {"program_id", "quotaType"})
})
public class AdmissionSequence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Enumerated(EnumType.STRING)
    private QuotaType quotaType;

    private int lastNumber;

    @ManyToOne
    @JoinColumn(name = "program_id", nullable = false)
    private Program program;

    public Long getId() { return id; }
    
    public QuotaType getQuotaType() {
        return quotaType;
    }

    public void setQuotaType(QuotaType quotaType) {
        this.quotaType = quotaType;
    }

    public int getLastNumber() { return lastNumber; }
    public void setLastNumber(int lastNumber) { this.lastNumber = lastNumber; }

    public Program getProgram() { return program; }
    public void setProgram(Program program) { this.program = program; }
}