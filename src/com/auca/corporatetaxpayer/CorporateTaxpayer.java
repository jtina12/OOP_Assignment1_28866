package com.auca.corporatetaxpayer;

import com.auca.abstracts.RegisteredTaxpayer;
import com.auca.exceptions.ValidationException;

import java.math.BigDecimal;
import java.time.LocalDate;

public class CorporateTaxpayer extends RegisteredTaxpayer {

    private String companyRegistrationNo;
    private String legalName;
    private LocalDate incorporationDate;
    private String businessSector;
    private String authorizedRepresentative;
    private BigDecimal annualTurnover;

    public CorporateTaxpayer(String partyId, String firstName, String lastName, String email, String phoneNumber,
            LocalDate dateOfBirth, boolean active, String tin, LocalDate registrationDate, String taxpayerStatus,
            String district, String sector, String taxOffice, String companyRegistrationNo, String legalName,
            LocalDate incorporationDate, String businessSector, String authorizedRepresentative,
            BigDecimal annualTurnover) {
        super(partyId, firstName, lastName, email, phoneNumber, dateOfBirth, active, tin, registrationDate,
                taxpayerStatus, district, sector, taxOffice);
        this.companyRegistrationNo = companyRegistrationNo;
        this.legalName = legalName;
        this.incorporationDate = incorporationDate;
        this.businessSector = businessSector;
        this.authorizedRepresentative = authorizedRepresentative;
        this.annualTurnover = annualTurnover;
    }
    public String getCompanyRegistrationNo() {
        return companyRegistrationNo;
    }

    public String getLegalName() {
        return legalName;
    }

    public LocalDate getIncorporationDate() {
        return incorporationDate;
    }

    public String getBusinessSector() {
        return businessSector;
    }

    public String getAuthorizedRepresentative() {
        return authorizedRepresentative;
    }

    public BigDecimal getAnnualTurnover() {
        return annualTurnover;
    }

    public void setBusinessSector(String businessSector) {
        this.businessSector = businessSector;
    }

    public void setAuthorizedRepresentative(String authorizedRepresentative) {
        this.authorizedRepresentative = authorizedRepresentative;
    }

    public void setAnnualTurnover(BigDecimal annualTurnover) {
        this.annualTurnover = annualTurnover;
    }

    @Override
    public void validate() throws ValidationException {

        super.validate();

        if (companyRegistrationNo == null ||
                !companyRegistrationNo.matches(
                    "[A-Z0-9-]{5,30}")) {
            throw new ValidationException(
                    "Company registration number must contain 5-30 uppercase letters, digits or hyphens.");
        }

        if (legalName == null ||
                legalName.trim().length() < 3 ||
                legalName.trim().length() > 120) {
            throw new ValidationException(
                    "Legal name must contain 3-120 characters.");
        }

        if (incorporationDate == null ||
                !incorporationDate.isBefore(getRegistrationDate())) {
            throw new ValidationException(
                    "Incorporation date must precede registration.");
        }

        if (businessSector == null ||
                businessSector.trim().isEmpty()) {
            throw new ValidationException(
                    "Business sector is required.");
        }

        if (authorizedRepresentative == null ||
                authorizedRepresentative.trim().isEmpty()) {
            throw new ValidationException(
                    "Authorized representative is required.");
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
        return "Company: " + legalName;
    }

    @Override
    public String getSummary() {
        return "Corporate Taxpayer | " + legalName +
                " | TIN: " + getTin();
    }

    @Override
    public void printDetails() {

        System.out.println("\n===== CORPORATE TAXPAYER =====");

        super.printDetails();

        System.out.println("Company Registration No: " +
                companyRegistrationNo);
        System.out.println("Legal Name: " + legalName);
        System.out.println("Incorporation Date: " +
                incorporationDate);
        System.out.println("Business Sector: " + businessSector);
        System.out.println("Authorized Representative: " +
                authorizedRepresentative);
        System.out.println("Annual Turnover: " + annualTurnover);
    }
}
