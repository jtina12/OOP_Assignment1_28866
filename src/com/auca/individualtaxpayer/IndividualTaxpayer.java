package com.auca.individualtaxpayer;

import com.auca.abstracts.RegisteredTaxpayer;
import com.auca.exceptions.ValidationException;

import java.math.BigDecimal;
import java.time.LocalDate;

public class IndividualTaxpayer extends RegisteredTaxpayer {

    private String nationalId;
    private String occupation;
    private String businessName;
    private LocalDate businessStartDate;
    private BigDecimal annualTurnover;
    private boolean resident;

    public IndividualTaxpayer(String partyId, String firstName, String lastName, String email, String phoneNumber,
            LocalDate dateOfBirth, boolean active, String tin, LocalDate registrationDate, String taxpayerStatus,
            String district, String sector, String taxOffice, String nationalId, String occupation, String businessName,
            LocalDate businessStartDate, BigDecimal annualTurnover, boolean resident) {
        super(partyId, firstName, lastName, email, phoneNumber, dateOfBirth, active, tin, registrationDate,
                taxpayerStatus, district, sector, taxOffice);
        this.nationalId = nationalId;
        this.occupation = occupation;
        this.businessName = businessName;
        this.businessStartDate = businessStartDate;
        this.annualTurnover = annualTurnover;
        this.resident = resident;
    }

    public String getNationalId() {
        return nationalId;
    }

    public String getOccupation() {
        return occupation;
    }

    public String getBusinessName() {
        return businessName;
    }

    public LocalDate getBusinessStartDate() {
        return businessStartDate;
    }

    public BigDecimal getAnnualTurnover() {
        return annualTurnover;
    }

    public boolean isResident() {
        return resident;
    }

    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }

    public void setBusinessName(String businessName) {
        this.businessName = businessName;
    }

    public void setAnnualTurnover(BigDecimal annualTurnover) {
        this.annualTurnover = annualTurnover;
    }

    public void setResident(boolean resident) {
        this.resident = resident;
    }

    @Override
    public void validate() throws ValidationException {

        super.validate();

        if (nationalId == null ||
                !nationalId.matches("[0-9]{16}")) {
            throw new ValidationException(
                "National ID must contain exactly 16 digits.");
        }

        if (occupation == null ||
                occupation.trim().isEmpty()) {
            throw new ValidationException(
                "Occupation is required.");
        }

        if (businessName == null ||
                businessName.trim().isEmpty()) {
            throw new ValidationException(
                "Business name is required.");
        }

        if (businessStartDate == null ||
                !businessStartDate.isBefore(getRegistrationDate())) {
            throw new ValidationException(
                "Business start date must precede registration.");
        }

        if (annualTurnover == null ||
                annualTurnover.compareTo(BigDecimal.ZERO) < 0 ||
                annualTurnover.compareTo(
                    new BigDecimal("999999999999.99")) > 0) {
            throw new ValidationException(
                "Invalid annual turnover.");
        }

        if (annualTurnover.scale() > 2) {
            throw new ValidationException(
                "Annual turnover cannot have more than 2 decimal places.");
        }
    }

    @Override
    public String getDisplayName() {
        return "Individual: " + super.getDisplayName();
    }

    @Override
    public String getSummary() {
        return "Individual Taxpayer | " +
               super.getSummary() +
               " | National ID: " + nationalId;
    }

    @Override
    public void printDetails() {

        System.out.println("\n===== INDIVIDUAL TAXPAYER =====");

        super.printDetails();

        System.out.println("National ID: " + nationalId);
        System.out.println("Occupation: " + occupation);
        System.out.println("Business Name: " + businessName);
        System.out.println("Business Start Date: " + businessStartDate);
        System.out.println("Annual Turnover: " + annualTurnover);
        System.out.println("Resident: " + resident);
    }
}
