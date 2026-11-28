package com.auca.taxtype;

import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.exceptions.ValidationException;

import java.math.BigDecimal;

public class TaxType implements Identifiable, Validatable {

    private String taxTypeId;
    private String taxCode;
    private String taxName;
    private BigDecimal rate;
    private String filingFrequency;
    private boolean active;

    public TaxType(String taxTypeId, String taxCode,
                   String taxName, BigDecimal rate,
                   String filingFrequency, boolean active) {

        this.taxTypeId = taxTypeId;
        this.taxCode = taxCode;
        this.taxName = taxName;
        this.rate = rate;
        this.filingFrequency = filingFrequency;
        this.active = active;
    }

    public String getTaxTypeId() {
        return taxTypeId;
    }

    public String getTaxCode() {
        return taxCode;
    }

    public String getTaxName() {
        return taxName;
    }

    public BigDecimal getRate() {
        return rate;
    }

    public String getFilingFrequency() {
        return filingFrequency;
    }

    public void setRate(BigDecimal rate) {
        this.rate = rate;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String getId() {
        return taxTypeId;
    }

    @Override
    public String getDisplayName() {
        return taxName;
    }

    @Override
    public boolean isActive() {
        return active;
    }

    @Override
    public void validate() throws ValidationException {

        if (taxTypeId == null || taxTypeId.trim().isEmpty()) {
            throw new ValidationException("Tax type ID is required.");
        }

        if (taxCode == null || taxCode.trim().isEmpty()) {
            throw new ValidationException("Tax code is required.");
        }

        if (taxName == null || taxName.trim().isEmpty()) {
            throw new ValidationException("Tax name is required.");
        }

        if (rate == null ||
                rate.compareTo(BigDecimal.ZERO) < 0 ||
                rate.compareTo(new BigDecimal("100")) > 0) {
            throw new ValidationException(
                    "Tax rate must be between 0 and 100.");
        }

        if (rate.scale() > 2) {
            throw new ValidationException(
                    "Tax rate cannot have more than 2 decimal places.");
        }

        if (filingFrequency == null ||
                !(filingFrequency.equals("MONTHLY") ||
                  filingFrequency.equals("QUARTERLY") ||
                  filingFrequency.equals("ANNUAL"))) {

            throw new ValidationException(
                    "Frequency must be MONTHLY, QUARTERLY or ANNUAL.");
        }
    }

    @Override
    public void printDetails() {
        System.out.println("\n===== TAX TYPE =====");
        System.out.println("ID: " + taxTypeId);
        System.out.println("Code: " + taxCode);
        System.out.println("Name: " + taxName);
        System.out.println("Rate: " + rate + "%");
        System.out.println("Frequency: " + filingFrequency);
        System.out.println("Active: " + active);
    }

    @Override
    public String getSummary() {
        return taxName + " (" + taxCode + ") - " + rate + "%";
    }
}
