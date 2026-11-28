package com.auca.taxdeclaration;

import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.taxobligation.TaxObligation;
import com.auca.exceptions.ValidationException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

public class TaxDeclaration implements Identifiable, Validatable {

    private String declarationId;
    private TaxObligation obligation;
    private LocalDate filingDate;
    private BigDecimal taxableAmount;
    private BigDecimal declaredTax;
    private String status;

    public TaxDeclaration(
            String declarationId,
            TaxObligation obligation,
            LocalDate filingDate,
            BigDecimal taxableAmount,
            BigDecimal declaredTax,
            String status) {

        this.declarationId = declarationId;
        this.obligation = obligation;
        this.filingDate = filingDate;
        this.taxableAmount = taxableAmount;
        this.declaredTax = declaredTax;

        if (filingDate != null && obligation != null &&
                obligation.getDueDate() != null &&
                filingDate.isAfter(obligation.getDueDate())) {

            this.status = "LATE";

        } else {
            this.status = status;
        }
    }

    public String getDeclarationId() {
        return declarationId;
    }

    public TaxObligation getObligation() {
        return obligation;
    }

    public LocalDate getFilingDate() {
        return filingDate;
    }

    public BigDecimal getTaxableAmount() {
        return taxableAmount;
    }

    public BigDecimal getDeclaredTax() {
        return declaredTax;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String getId() {
        return declarationId;
    }

    @Override
    public String getDisplayName() {
        return "Declaration: " + declarationId;
    }

    @Override
    public boolean isActive() {
        return status != null && !status.equals("REJECTED");
    }

    public BigDecimal calculateExpectedTax() {

        return taxableAmount
                .multiply(obligation.getTaxType().getRate())
                .divide(new BigDecimal("100"),
                        2, RoundingMode.HALF_UP);
    }

    @Override
    public void validate() throws ValidationException {

        if (declarationId == null ||
                declarationId.trim().isEmpty()) {
            throw new ValidationException(
                    "Declaration ID is required.");
        }

        if (obligation == null) {
            throw new ValidationException(
                    "A valid tax obligation is required.");
        }

        if (!obligation.isActive()) {
            throw new ValidationException(
                    "The obligation is not active.");
        }

        if (filingDate == null ||
                filingDate.isAfter(LocalDate.now())) {
            throw new ValidationException(
                    "Invalid filing date.");
        }

        if (taxableAmount == null ||
                taxableAmount.compareTo(BigDecimal.ZERO) < 0 ||
                taxableAmount.compareTo(
                    new BigDecimal("999999999999.99")) > 0) {
            throw new ValidationException(
                    "Invalid taxable amount.");
        }

        if (taxableAmount.scale() > 2) {
            throw new ValidationException(
                    "Taxable amount cannot have more than 2 decimal places.");
        }

        if (declaredTax == null ||
                declaredTax.compareTo(BigDecimal.ZERO) < 0 ||
                declaredTax.compareTo(
                    new BigDecimal("999999999999.99")) > 0) {
            throw new ValidationException(
                    "Invalid declared tax.");
        }

        if (declaredTax.scale() > 2) {
            throw new ValidationException(
                    "Declared tax cannot have more than 2 decimal places.");
        }

        if (status == null ||
                !(status.equals("SUBMITTED") ||
                  status.equals("LATE") ||
                  status.equals("REJECTED"))) {
            throw new ValidationException(
                    "Invalid declaration status.");
        }

        BigDecimal expectedTax = calculateExpectedTax();

        BigDecimal difference = declaredTax.subtract(expectedTax)
                .abs();

        if (difference.compareTo(new BigDecimal("0.01")) > 0) {
            throw new ValidationException(
                    "Incorrect declared tax. Expected: " +
                    expectedTax);
        }

        if (filingDate.isAfter(obligation.getDueDate()) &&
                !status.equals("LATE") &&
                !status.equals("REJECTED")) {

            throw new ValidationException(
                    "Late filing must have LATE status.");
        }

        if (!filingDate.isAfter(obligation.getDueDate()) &&
                status.equals("LATE")) {

            throw new ValidationException(
                    "Declaration cannot be marked late when filed on time.");
        }
    }

    @Override
    public void printDetails() {

        System.out.println("\n===== TAX DECLARATION =====");

        System.out.println("Declaration ID: " + declarationId);
        System.out.println("Obligation ID: " +
                obligation.getObligationId());
        System.out.println("Taxpayer: " +
                obligation.getTaxpayer().getDisplayName());
        System.out.println("Tax Type: " +
                obligation.getTaxType().getTaxName());
        System.out.println("Filing Date: " + filingDate);
        System.out.println("Taxable Amount: " + taxableAmount);
        System.out.println("Declared Tax: " + declaredTax);
        System.out.println("Expected Tax: " +
                calculateExpectedTax());
        System.out.println("Status: " + status);
    }

    @Override
    public String getSummary() {
        return declarationId + " | Tax: " +
                declaredTax + " | Status: " + status;
    }
}
