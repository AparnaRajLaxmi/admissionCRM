package com.admissioncrm.entity;

import jakarta.persistence.*;

@Entity
public class SeatMatrix {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int totalIntake;

    private int kcetQuota;
    private int comedkQuota;
    private int managementQuota;

    private int kcetFilled = 0;
    private int comedkFilled = 0;
    private int managementFilled = 0;

    @OneToOne
    @JoinColumn(name = "program_id", nullable = false, unique = true)
    private Program program;

    public Long getId() { return id; }

    public int getTotalIntake() { return totalIntake; }
    public void setTotalIntake(int totalIntake) { this.totalIntake = totalIntake; }

    public int getKcetQuota() { return kcetQuota; }
    public void setKcetQuota(int kcetQuota) { this.kcetQuota = kcetQuota; }

    public int getComedkQuota() { return comedkQuota; }
    public void setComedkQuota(int comedkQuota) { this.comedkQuota = comedkQuota; }

    public int getManagementQuota() { return managementQuota; }
    public void setManagementQuota(int managementQuota) { this.managementQuota = managementQuota; }

    public int getKcetFilled() { return kcetFilled; }
    public void setKcetFilled(int kcetFilled) { this.kcetFilled = kcetFilled; }

    public int getComedkFilled() { return comedkFilled; }
    public void setComedkFilled(int comedkFilled) { this.comedkFilled = comedkFilled; }

    public int getManagementFilled() { return managementFilled; }
    public void setManagementFilled(int managementFilled) { this.managementFilled = managementFilled; }

    public Program getProgram() { return program; }
    public void setProgram(Program program) { this.program = program; }
}