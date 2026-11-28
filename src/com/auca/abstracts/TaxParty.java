package com.auca.abstracts;

import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.exceptions.ValidationException;

import java.time.LocalDate;

public abstract class TaxParty implements Identifiable, Validatable {

    private String partyId;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private LocalDate dateOfBirth;

    private boolean active;

    public String getPartyId() {
        return partyId;
    }

    public TaxParty(String partyId, String firstName, String lastName, String email, String phoneNumber,
            LocalDate dateOfBirth, boolean active) {
        this.partyId = partyId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.dateOfBirth = dateOfBirth;
        this.active = active;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String getId() {
        return partyId;
    }

    @Override
    public String getDisplayName() {
        return firstName + " " + lastName;
    }

    @Override
    public boolean isActive() {
        return active;
    }

    @Override
    public void validate() throws ValidationException {

        if (partyId == null || partyId.trim().isEmpty()) {
            throw new ValidationException("Party ID is required.");
        }

        if (firstName == null || firstName.trim().length() < 2
                || firstName.trim().length() > 60) {
            throw new ValidationException(
                "First name must contain 2-60 characters.");
        }

        if (lastName == null || lastName.trim().length() < 2
                || lastName.trim().length() > 60) {
            throw new ValidationException(
                "Last name must contain 2-60 characters.");
        }

        if (email == null || !email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
                || email.length() > 120) {
            throw new ValidationException("Invalid email address.");
        }

        if (phoneNumber == null || !phoneNumber.matches(
                "\\+?[0-9]{10,15}")) {
            throw new ValidationException("Invalid phone number.");
        }

        if (dateOfBirth == null ||
                !dateOfBirth.isBefore(LocalDate.now())) {
            throw new ValidationException(
                "Date of birth must be in the past.");
        }
    }

    @Override
    public void printDetails() {
        System.out.println("Party ID: " + partyId);
        System.out.println("Name: " + getDisplayName());
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phoneNumber);
        System.out.println("Date of Birth: " + dateOfBirth);
        System.out.println("Active: " + active);
    }

    @Override
    public String getSummary() {
        return getDisplayName() + " (" + partyId + ")";
    }
}
