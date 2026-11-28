package com.auca.revenueofficer;

import com.auca.abstracts.TaxParty;
import com.auca.exceptions.ValidationException;

import java.math.BigDecimal;
import java.time.LocalDate;

public class RevenueOfficer extends TaxParty {

    private String staffNumber;
    private String department;
    private String role;
    private LocalDate hireDate;
    private BigDecimal approvalLimit;
    private boolean active;

    public RevenueOfficer(String partyId, String firstName, String lastName, String email, String phoneNumber,
            LocalDate dateOfBirth, boolean active, String staffNumber, String department, String role,
            LocalDate hireDate, BigDecimal approvalLimit, boolean active2) {
        super(partyId, firstName, lastName, email, phoneNumber, dateOfBirth, active);
        this.staffNumber = staffNumber;
        this.department = department;
        this.role = role;
        this.hireDate = hireDate;
        this.approvalLimit = approvalLimit;
        this.active = active2;
    }

    public String getStaffNumber() {
        return staffNumber;
    }

    public String getDepartment() {
        return department;
    }

    public String getRole() {
        return role;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public BigDecimal getApprovalLimit() {
        return approvalLimit;
    }

    @Override
    public boolean isActive() {
        return super.isActive() && active;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setApprovalLimit(BigDecimal approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public void validate() throws ValidationException {

        super.validate();

        if (staffNumber == null ||
                staffNumber.trim().isEmpty()) {
            throw new ValidationException(
                    "Staff number is required.");
        }

        if (department == null ||
                department.trim().isEmpty()) {
            throw new ValidationException(
                    "Department is required.");
        }

        if (role == null ||
                role.trim().isEmpty()) {
            throw new ValidationException(
                    "Role is required.");
        }

        if (hireDate == null ||
                hireDate.isAfter(LocalDate.now())) {
            throw new ValidationException(
                    "Invalid hire date.");
        }

        if (approvalLimit == null ||
                approvalLimit.compareTo(BigDecimal.ZERO) < 0 ||
                approvalLimit.compareTo(
                    new BigDecimal("999999999999.99")) > 0) {
            throw new ValidationException(
                    "Invalid approval limit.");
        }

        if (approvalLimit.scale() > 2) {
            throw new ValidationException(
                    "Approval limit cannot have more than 2 decimal places.");
        }
    }

    @Override
    public String getDisplayName() {
        return "Officer: " + super.getDisplayName();
    }

    @Override
    public String getSummary() {
        return "Revenue Officer | " + getDisplayName() +
                " | Staff No: " + staffNumber;
    }

    @Override
    public void printDetails() {

        System.out.println("\n===== REVENUE OFFICER =====");

        super.printDetails();

        System.out.println("Staff Number: " + staffNumber);
        System.out.println("Department: " + department);
        System.out.println("Role: " + role);
        System.out.println("Hire Date: " + hireDate);
        System.out.println("Approval Limit: " + approvalLimit);
        System.out.println("Officer Active: " + active);
    }
}
