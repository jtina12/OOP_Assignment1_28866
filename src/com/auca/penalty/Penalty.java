package com.auca.penalty;

import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.exceptions.ValidationException;
import com.auca.taxobligation.TaxObligation;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Penalty implements Identifiable, Validatable {

    private String penaltyId;
    private TaxObligation obligation;
    private String penaltyType;
    private BigDecimal baseAmount;
    private BigDecimal penaltyRate;
    private BigDecimal penaltyAmount;

    public Penalty(String penaltyId, TaxObligation obligation,
                   String penaltyType, BigDecimal baseAmount,
                   BigDecimal penaltyRate) {

        this.penaltyId = penaltyId;
        this.obligation = obligation;
        this.penaltyType = penaltyType;
        this.baseAmount = baseAmount;
        this.penaltyRate = penaltyRate;
        this.penaltyAmount = calculatePenaltyAmount();
    }

    public String getPenaltyId() {
        return penaltyId;
    }

    public TaxObligation getObligation() {
        return obligation;
    }

    public String getPenaltyType() {
        return penaltyType;
    }

    public BigDecimal getBaseAmount() {
        return baseAmount;
    }

    public BigDecimal getPenaltyRate() {
        return penaltyRate;
    }

    public BigDecimal getPenaltyAmount() {
        return penaltyAmount;
    }

    public BigDecimal calculatePenaltyAmount() {

        if (baseAmount == null || penaltyRate == null) {
            return BigDecimal.ZERO;
        }

        return baseAmount.multiply(penaltyRate)
                .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
    }

    @Override
    public String getId() {
        return penaltyId;
    }

    @Override
    public String getDisplayName() {
        return "Penalty " + penaltyId;
    }

    @Override
    public boolean isActive() {
        return obligation != null;
    }

    @Override
    public void validate() throws ValidationException {

        if (penaltyId == null || penaltyId.trim().isEmpty()) {
            throw new ValidationException("Penalty ID is required.");
        }

        if (obligation == null) {
            throw new ValidationException("A tax obligation is required.");
        }

        if (penaltyType == null || penaltyType.trim().isEmpty()) {
            throw new ValidationException("Penalty type is required.");
        }

        if (baseAmount == null || baseAmount.signum() < 0) {
            throw new ValidationException(
                "Penalty base amount cannot be negative."
            );
        }

        if (penaltyRate == null
                || penaltyRate.compareTo(BigDecimal.ZERO) < 0
                || penaltyRate.compareTo(new BigDecimal("100")) > 0) {
            throw new ValidationException(
                "Penalty rate must be between 0 and 100."
            );
        }

        BigDecimal maximum = new BigDecimal("999999999999.99");

        if (baseAmount.compareTo(maximum) > 0
                || penaltyAmount.compareTo(maximum) > 0) {
            throw new ValidationException(
                "Penalty amount exceeds the maximum allowed amount."
            );
        }

        if (baseAmount.scale() > 2 || penaltyRate.scale() > 2) {
            throw new ValidationException(
                "Penalty values cannot have more than 2 decimal places."
            );
        }

        BigDecimal expectedAmount = calculatePenaltyAmount();

        if (penaltyAmount.compareTo(expectedAmount) != 0) {
            throw new ValidationException(
                "Penalty amount does not match the calculated amount."
            );
        }
    }

    @Override
    public void printDetails() {
        System.out.println("Penalty ID: " + penaltyId);
        System.out.println("Obligation ID: " + obligation.getId());
        System.out.println("Penalty Type: " + penaltyType);
        System.out.println("Base Amount: " + baseAmount);
        System.out.println("Penalty Rate: " + penaltyRate + "%");
        System.out.println("Penalty Amount: " + penaltyAmount);
    }

    @Override
    public String getSummary() {
        return penaltyId + " | " + penaltyType
                + " | Penalty: " + penaltyAmount;
    }
}
