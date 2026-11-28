package com.auca.taxassessment;

import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.exceptions.ValidationException;
import com.auca.taxdeclaration.TaxDeclaration;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TaxAssessment implements Identifiable, Validatable {

    private String assessmentId;
    private TaxDeclaration declaration;
    private BigDecimal assessedTax;
    private BigDecimal adjustmentAmount;
    private LocalDate assessmentDate;
    private String status;

    private String adjustmentReason;

    public TaxAssessment(String assessmentId, TaxDeclaration declaration,
                         BigDecimal assessedTax, BigDecimal adjustmentAmount,
                         LocalDate assessmentDate, String status,
                         String adjustmentReason) {

        this.assessmentId = assessmentId;
        this.declaration = declaration;
        this.assessedTax = assessedTax;
        this.adjustmentAmount = adjustmentAmount;
        this.assessmentDate = assessmentDate;
        this.status = status;
        this.adjustmentReason = adjustmentReason;
    }

    public String getAssessmentId() {
        return assessmentId;
    }

    public TaxDeclaration getDeclaration() {
        return declaration;
    }

    public BigDecimal getAssessedTax() {
        return assessedTax;
    }

    public BigDecimal getAdjustmentAmount() {
        return adjustmentAmount;
    }

    public LocalDate getAssessmentDate() {
        return assessmentDate;
    }

    public String getStatus() {
        return status;
    }

    public String getAdjustmentReason() {
        return adjustmentReason;
    }

    public BigDecimal getAssessmentTotal() {
        return assessedTax.add(adjustmentAmount);
    }

    public void confirm() throws ValidationException {
        if (!"DRAFT".equals(status)) {
            throw new ValidationException(
                "Only a DRAFT assessment can be confirmed."
            );
        }

        validate();
        status = "CONFIRMED";
    }

    public void cancel() throws ValidationException {
        if (!"DRAFT".equals(status)) {
            throw new ValidationException(
                "Only a DRAFT assessment can be cancelled."
            );
        }

        status = "CANCELLED";
    }

    @Override
    public String getId() {
        return assessmentId;
    }

    @Override
    public String getDisplayName() {
        return "Assessment " + assessmentId;
    }

    @Override
    public boolean isActive() {
        return !"CANCELLED".equals(status);
    }

    @Override
    public void validate() throws ValidationException {

        if (assessmentId == null || assessmentId.trim().isEmpty()) {
            throw new ValidationException("Assessment ID is required.");
        }

        if (declaration == null) {
            throw new ValidationException("A declaration is required.");
        }

        if ("REJECTED".equals(declaration.getStatus())) {
            throw new ValidationException(
                "A rejected declaration cannot be assessed."
            );
        }

        if (assessedTax == null || adjustmentAmount == null) {
            throw new ValidationException(
                "Assessed tax and adjustment amount are required."
            );
        }

        if (assessedTax.signum() < 0 || adjustmentAmount.abs().compareTo(
                new BigDecimal("999999999999.99")) > 0
                || assessedTax.compareTo(new BigDecimal("999999999999.99")) > 0) {
            throw new ValidationException("Invalid assessment amount.");
        }

        if (assessedTax.scale() > 2 || adjustmentAmount.scale() > 2) {
            throw new ValidationException(
                "Assessment amounts cannot have more than 2 decimal places."
            );
        }

        if (getAssessmentTotal().signum() < 0) {
            throw new ValidationException(
                "The final assessment total cannot be negative."
            );
        }

        if (getAssessmentTotal().compareTo(
                new BigDecimal("999999999999.99")) > 0) {
            throw new ValidationException(
                "Assessment total exceeds the maximum allowed amount."
            );
        }

        if (adjustmentAmount.compareTo(BigDecimal.ZERO) != 0
                && (adjustmentReason == null
                || adjustmentReason.trim().isEmpty())) {
            throw new ValidationException(
                "An adjustment reason is required when an adjustment is made."
            );
        }

        if (assessmentDate == null || assessmentDate.isAfter(LocalDate.now())) {
            throw new ValidationException(
                "Assessment date is required and cannot be in the future."
            );
        }

        if (!"DRAFT".equals(status)
                && !"CONFIRMED".equals(status)
                && !"CANCELLED".equals(status)) {
            throw new ValidationException("Invalid assessment status.");
        }
    }

    @Override
    public void printDetails() {
        System.out.println("Assessment ID: " + assessmentId);
        System.out.println("Declaration: " + declaration.getId());
        System.out.println("Assessed Tax: " + assessedTax);
        System.out.println("Adjustment: " + adjustmentAmount);
        System.out.println("Total: " + getAssessmentTotal());
        System.out.println("Assessment Date: " + assessmentDate);
        System.out.println("Status: " + status);
        System.out.println("Adjustment Reason: " + adjustmentReason);
    }

    @Override
    public String getSummary() {
        return assessmentId + " | Total: " + getAssessmentTotal()
                + " | Status: " + status;
    }
}
