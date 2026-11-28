package com.auca.taxclearance;

import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.exceptions.ValidationException;
import com.auca.exceptions.UnauthorizedApprovalException;
import com.auca.abstracts.RegisteredTaxpayer;
import com.auca.revenueofficer.RevenueOfficer;

import java.time.LocalDate;

public class TaxClearance implements Identifiable, Validatable {

    private String clearanceId;
    private RegisteredTaxpayer taxpayer;
    private LocalDate requestDate;
    private LocalDate expiryDate;
    private String status;
    private RevenueOfficer approvedBy;

    private LocalDate approvalDate;

    public TaxClearance(String clearanceId, RegisteredTaxpayer taxpayer,
                        LocalDate requestDate, LocalDate expiryDate,
                        String status, RevenueOfficer approvedBy) {

        this.clearanceId = clearanceId;
        this.taxpayer = taxpayer;
        this.requestDate = requestDate;
        this.expiryDate = expiryDate;
        this.status = status;
        this.approvedBy = approvedBy;
        this.approvalDate = null;
    }

    public String getClearanceId() {
        return clearanceId;
    }

    public RegisteredTaxpayer getTaxpayer() {
        return taxpayer;
    }

    public LocalDate getRequestDate() {
        return requestDate;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public String getStatus() {
        return status;
    }

    public RevenueOfficer getApprovedBy() {
        return approvedBy;
    }

    public LocalDate getApprovalDate() {
        return approvalDate;
    }

    public void issue(RevenueOfficer officer, boolean eligibilityConfirmed)
            throws ValidationException, UnauthorizedApprovalException {

        validate();

        if (!"PENDING".equals(status)) {
            throw new ValidationException(
                "Only a pending clearance can be issued."
            );
        }

        if (officer == null || !officer.isActive()) {
            throw new UnauthorizedApprovalException(
                "An active revenue officer is required."
            );
        }

        if (!eligibilityConfirmed) {
            throw new ValidationException(
                "Taxpayer does not meet the clearance requirements."
            );
        }

        this.approvedBy = officer;
        this.approvalDate = LocalDate.now();
        this.status = "ISSUED";
    }

    @Override
    public String getId() {
        return clearanceId;
    }

    @Override
    public String getDisplayName() {
        return "Tax Clearance " + clearanceId;
    }

    @Override
    public boolean isActive() {
        return "ISSUED".equals(status)
                && expiryDate != null
                && !expiryDate.isBefore(LocalDate.now());
    }

    @Override
    public void validate() throws ValidationException {

        if (clearanceId == null || clearanceId.trim().isEmpty()) {
            throw new ValidationException("Clearance ID is required.");
        }

        if (taxpayer == null) {
            throw new ValidationException("A taxpayer is required.");
        }

        if (!taxpayer.isActive()) {
            throw new ValidationException(
                "Only an active taxpayer can request clearance."
            );
        }

        if (requestDate == null || requestDate.isAfter(LocalDate.now())) {
            throw new ValidationException(
                "Request date is required and cannot be in the future."
            );
        }

        if (expiryDate == null || !expiryDate.isAfter(requestDate)) {
            throw new ValidationException(
                "Expiry date must be after the request date."
            );
        }

        if (!"PENDING".equals(status)
                && !"ISSUED".equals(status)
                && !"REJECTED".equals(status)) {
            throw new ValidationException("Invalid clearance status.");
        }

        if ("ISSUED".equals(status)) {

            if (approvedBy == null || !approvedBy.isActive()) {
                throw new ValidationException(
                    "An issued clearance must have an active approving officer."
                );
            }

            if (approvalDate == null
                    || approvalDate.isAfter(LocalDate.now())) {
                throw new ValidationException(
                    "A valid approval date is required."
                );
            }
        }
    }

    @Override
    public void printDetails() {
        System.out.println("Clearance ID: " + clearanceId);
        System.out.println("Taxpayer: " + taxpayer.getDisplayName());
        System.out.println("Request Date: " + requestDate);
        System.out.println("Expiry Date: " + expiryDate);
        System.out.println("Status: " + status);

        if (approvedBy != null) {
            System.out.println("Approved By: " + approvedBy.getDisplayName());
        }

        if (approvalDate != null) {
            System.out.println("Approval Date: " + approvalDate);
        }
    }

    @Override
    public String getSummary() {
        return clearanceId + " | Taxpayer: " + taxpayer.getTin()
                + " | Status: " + status;
    }
}
