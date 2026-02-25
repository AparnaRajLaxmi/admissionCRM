package com.admissioncrm.dto;

public class DashboardResponse {

    private int totalIntake;
    private int totalAllocated;
    private int totalConfirmed;

    private int kcetFilled;
    private int comedkFilled;
    private int managementFilled;

    private int remainingSeats;

    private long pendingDocuments;
    private long pendingFees;

    // ----- GETTERS & SETTERS -----

    public int getTotalIntake() { return totalIntake; }
    public void setTotalIntake(int totalIntake) { this.totalIntake = totalIntake; }

    public int getTotalAllocated() { return totalAllocated; }
    public void setTotalAllocated(int totalAllocated) { this.totalAllocated = totalAllocated; }

    public int getTotalConfirmed() { return totalConfirmed; }
    public void setTotalConfirmed(int totalConfirmed) { this.totalConfirmed = totalConfirmed; }

    public int getKcetFilled() { return kcetFilled; }
    public void setKcetFilled(int kcetFilled) { this.kcetFilled = kcetFilled; }

    public int getComedkFilled() { return comedkFilled; }
    public void setComedkFilled(int comedkFilled) { this.comedkFilled = comedkFilled; }

    public int getManagementFilled() { return managementFilled; }
    public void setManagementFilled(int managementFilled) { this.managementFilled = managementFilled; }

    public int getRemainingSeats() { return remainingSeats; }
    public void setRemainingSeats(int remainingSeats) { this.remainingSeats = remainingSeats; }

    public long getPendingDocuments() { return pendingDocuments; }
    public void setPendingDocuments(long pendingDocuments) { this.pendingDocuments = pendingDocuments; }

    public long getPendingFees() { return pendingFees; }
    public void setPendingFees(long pendingFees) { this.pendingFees = pendingFees; }
}