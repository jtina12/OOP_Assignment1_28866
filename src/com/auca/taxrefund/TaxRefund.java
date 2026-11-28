package com.auca.taxrefund;

import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.exceptions.ValidationException;
import com.auca.exceptions.UnauthorizedApprovalException;
import com.auca.abstracts.RegisteredTaxpayer;
import com.auca.revenueofficer.RevenueOfficer;
import com.auca.taxassessment.TaxAssessment;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TaxRefund implements Identifiable, Validatable {

    private String refundId;
    private RegisteredTaxpayer taxpayer;
    private TaxAssessment assessment;
    private BigDecimal requestedAmount;
    private LocalDate requestDate;
    private String status;

    private RevenueOfficer approvedBy;

    public TaxRefund(String refundId, RegisteredTaxpayer taxpayer,
                     TaxAssessment assessment, BigDecimal requestedAmount,
                     LocalDate requestDate, String status) {

        this.refundId = refundId;
        this.taxpayer = taxpayer;
        this.assessment = assessment;
        this.requestedAmount = requestedAmount;
        this.requestDate = requestDate;
        this.status = status;
        this.approvedBy = null;
    }

    public String getRefundId() {
        return refundId;
    }

    public RegisteredTaxpayer getTaxpayer() {
        return taxpayer;
    }

    public TaxAssessment getAssessment() {
        return assessment;
    }

    public BigDecimal getRequestedAmount() {
        return requestedAmount;
    }

    public LocalDate getRequestDate() {
        return requestDate;
    }

    public String getStatus() {
        return status;
    }

    public RevenueOfficer getApprovedBy() {
        return approvedBy;
    }

    public void approve(RevenueOfficer officer,
                        BigDecimal verifiedOverpayment)
            throws ValidationException, UnauthorizedApprovalException {

        validate();

        if (!"PENDING".equals(status)) {
            throw new ValidationException(
                "Only a pending refund can be approved."
            );
        }

        if (officer == null || !officer.isActive()) {
            throw new UnauthorizedApprovalException(
                "An active revenue officer is required."
            );
        }

        if (verifiedOverpayment == null
                || verifiedOverpayment.compareTo(BigDecimal.ZERO) <= 0
                || requestedAmount.compareTo(verifiedOverpayment) > 0) {
            throw new ValidationException(
                "Refund cannot exceed the verified overpayment."
            );
        }

        if (officer.getApprovalLimit() == null
                || requestedAmount.compareTo(officer.getApprovalLimit()) > 0) {
            throw new UnauthorizedApprovalException(
                "Officer does not have sufficient approval authority."
            );
        }

        this.approvedBy = officer;
        this.status = "APPROVED";
    }

    @Override
    public String getId() {
        return refundId;
    }

    @Override
    public String getDisplayName() {
        return "Refund " + refundId;
    }

    @Override
    public boolean isActive() {
        return "PENDING".equals(status) || "APPROVED".equals(status);
    }

    @Override
    public void validate() throws ValidationException {

        if (refundId == null || refundId.trim().isEmpty()) {
            throw new ValidationException("Refund ID is required.");
        }

        if (taxpayer == null || assessment == null) {
            throw new ValidationException(
                "Taxpayer and assessment references are required."
            );
        }

        if (!taxpayer.isActive()) {
            throw new ValidationException(
                "Refund requires an active taxpayer."
            );
        }

        if (!taxpayer.equals(assessment.getDeclaration().getObligation()
                .getTaxpayer())) {
            throw new ValidationException(
                "The assessment does not belong to this taxpayer."
            );
        }

        if (!"CONFIRMED".equals(assessment.getStatus())) {
            throw new ValidationException(
                "Refund requires a confirmed assessment."
            );
        }

        if (requestedAmount == null
                || requestedAmount.compareTo(BigDecimal.ZERO) <= 0
                || requestedAmount.compareTo(
                    new BigDecimal("999999999999.99")) > 0
                || requestedAmount.scale() > 2) {
            throw new ValidationException(
                "Invalid refund amount."
            );
        }

        if (requestDate == null || requestDate.isAfter(LocalDate.now())) {
            throw new ValidationException(
                "Refund request date is required and cannot be in the future."
            );
        }

        if (!"PENDING".equals(status)
                && !"APPROVED".equals(status)
                && !"REJECTED".equals(status)) {
            throw new ValidationException("Invalid refund status.");
        }

        if ("APPROVED".equals(status) && approvedBy == null) {
            throw new ValidationException(
                "An approved refund must have an approving officer."
            );
        }
    }

    @Override
    public void printDetails() {
        System.out.println("Refund ID: " + refundId);
        System.out.println("Taxpayer: " + taxpayer.getDisplayName());
        System.out.println("Assessment: " + assessment.getId());
        System.out.println("Requested Amount: " + requestedAmount);
        System.out.println("Request Date: " + requestDate);
        System.out.println("Status: " + status);

        if (approvedBy != null) {
            System.out.println("Approved By: " + approvedBy.getDisplayName());
        }
    }

    @Override
    public String getSummary() {
        return refundId + " | Amount: " + requestedAmount
                + " | Status: " + status;
    }
}
