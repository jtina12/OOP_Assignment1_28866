package com.auca.abstracts;

import com.auca.exceptions.ValidationException;
import java.time.LocalDate;

public abstract class RegisteredTaxpayer extends TaxParty {

    private String tin;
    private LocalDate registrationDate;
    private String taxpayerStatus;
    private String district;
    private String sector;
    private String taxOffice;

    public RegisteredTaxpayer(String partyId, String firstName, String lastName, String email, String phoneNumber,
            LocalDate dateOfBirth, boolean active, String tin, LocalDate registrationDate, String taxpayerStatus,
            String district, String sector, String taxOffice) {
        super(partyId, firstName, lastName, email, phoneNumber, dateOfBirth, active);
        this.tin = tin;
        this.registrationDate = registrationDate;
        this.taxpayerStatus = taxpayerStatus;
        this.district = district;
        this.sector = sector;
        this.taxOffice = taxOffice;
    }

    public String getTin() {
        return tin;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public String getTaxpayerStatus() {
        return taxpayerStatus;
    }

    public String getDistrict() {
        return district;
    }

    public String getSector() {
        return sector;
    }

    public String getTaxOffice() {
        return taxOffice;
    }

    public void setTaxpayerStatus(String taxpayerStatus) {
        this.taxpayerStatus = taxpayerStatus;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public void setSector(String sector) {
        this.sector = sector;
    }

    public void setTaxOffice(String taxOffice) {
        this.taxOffice = taxOffice;
    }

    @Override
    public void validate() throws ValidationException {

        super.validate();

        if (tin == null || !tin.matches("[0-9]{9}")) {
            throw new ValidationException(
                "TIN must contain exactly 9 digits.");
        }

        if (registrationDate == null ||
                registrationDate.isAfter(LocalDate.now())) {
            throw new ValidationException(
                "Invalid registration date.");
        }

        if (!getDateOfBirth().isBefore(registrationDate)) {
            throw new ValidationException(
                "Date of birth must precede registration.");
        }

        if (taxpayerStatus == null ||
                !taxpayerStatus.matches(
                    "ACTIVE|INACTIVE|SUSPENDED")) {
            throw new ValidationException(
                "Invalid taxpayer status.");
        }

        if (district == null || district.trim().isEmpty()) {
            throw new ValidationException("District is required.");
        }

        if (sector == null || sector.trim().isEmpty()) {
            throw new ValidationException("Sector is required.");
        }

        if (taxOffice == null || taxOffice.trim().isEmpty()) {
            throw new ValidationException("Tax office is required.");
        }
    }

    @Override
    public String getDisplayName() {
        return super.getDisplayName() + " - TIN: " + tin;
    }

    @Override
    public String getSummary() {
        return getDisplayName() +
               " | Status: " + taxpayerStatus;
    }

    @Override
    public void printDetails() {

        super.printDetails();

        System.out.println("TIN: " + tin);
        System.out.println("Registration Date: " + registrationDate);
        System.out.println("Taxpayer Status: " + taxpayerStatus);
        System.out.println("District: " + district);
        System.out.println("Sector: " + sector);
        System.out.println("Tax Office: " + taxOffice);
    }
    @Override
public boolean isActive() {
    return super.isActive()
            && "ACTIVE".equals(taxpayerStatus);
}
}
