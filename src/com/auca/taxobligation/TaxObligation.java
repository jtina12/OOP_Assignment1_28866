package com.auca.taxobligation;

import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.abstracts.RegisteredTaxpayer;
import com.auca.taxtype.TaxType;
import com.auca.exceptions.ValidationException;

import java.time.LocalDate;

public class TaxObligation implements Identifiable, Validatable {

    private String obligationId;
    private RegisteredTaxpayer taxpayer;
    private TaxType taxType;
    private LocalDate periodStart;
    private LocalDate periodEnd;
    private LocalDate dueDate;

    public TaxObligation(
            String obligationId,
            RegisteredTaxpayer taxpayer,
            TaxType taxType,
            LocalDate periodStart,
            LocalDate periodEnd,
            LocalDate dueDate) {

        this.obligationId = obligationId;
        this.taxpayer = taxpayer;
        this.taxType = taxType;
        this.periodStart = periodStart;
        this.periodEnd = periodEnd;
        this.dueDate = dueDate;
    }

    public String getObligationId() {
        return obligationId;
    }

    public RegisteredTaxpayer getTaxpayer() {
        return taxpayer;
    }

    public TaxType getTaxType() {
        return taxType;
    }

    public LocalDate getPeriodStart() {
        return periodStart;
    }

    public LocalDate getPeriodEnd() {
        return periodEnd;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    @Override
    public String getId() {
        return obligationId;
    }

    @Override
    public String getDisplayName() {
        return "Obligation: " + obligationId;
    }

    @Override
    public boolean isActive() {
        return taxpayer != null &&
               taxpayer.isActive() &&
               taxType != null &&
               taxType.isActive();
    }

    @Override
    public void validate() throws ValidationException {

        if (obligationId == null ||
                obligationId.trim().isEmpty()) {
            throw new ValidationException(
                    "Obligation ID is required.");
        }

        if (taxpayer == null) {
            throw new ValidationException(
                    "A taxpayer must be selected.");
        }

        if (taxType == null) {
            throw new ValidationException(
                    "A tax type must be selected.");
        }

        if (!taxpayer.isActive()) {
            throw new ValidationException(
                    "The taxpayer is not active.");
        }

        if (!taxType.isActive()) {
            throw new ValidationException(
                    "The tax type is not active.");
        }

        if (periodStart == null || periodEnd == null ||
                dueDate == null) {
            throw new ValidationException(
                    "All obligation dates are required.");
        }

        if (periodStart.isAfter(periodEnd)) {
            throw new ValidationException(
                    "Period start cannot be after period end.");
        }

        if (dueDate.isBefore(periodEnd)) {
            throw new ValidationException(
                    "Due date cannot precede period end.");
        }
    }

    @Override
    public void printDetails() {

        System.out.println("\n===== TAX OBLIGATION =====");
        System.out.println("Obligation ID: " + obligationId);
        System.out.println("Taxpayer: " +
                taxpayer.getDisplayName());
        System.out.println("TIN: " + taxpayer.getTin());
        System.out.println("Tax Type: " + taxType.getTaxName());
        System.out.println("Period Start: " + periodStart);
        System.out.println("Period End: " + periodEnd);
        System.out.println("Due Date: " + dueDate);
    }

    @Override
    public String getSummary() {
        return obligationId + " | " +
                taxpayer.getDisplayName() + " | " +
                taxType.getTaxName();
    }
}
