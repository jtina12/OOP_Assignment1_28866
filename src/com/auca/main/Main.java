package com.auca.main;

import java.util.Scanner;
import java.math.BigDecimal;
import java.time.LocalDate;

import com.auca.abstracts.RegisteredTaxpayer;
import com.auca.individualtaxpayer.IndividualTaxpayer;
import com.auca.corporatetaxpayer.CorporateTaxpayer;
import com.auca.revenueofficer.RevenueOfficer;
import com.auca.taxtype.TaxType;
import com.auca.taxobligation.TaxObligation;
import com.auca.taxdeclaration.TaxDeclaration;
import com.auca.taxassessment.TaxAssessment;
import com.auca.taxpayment.TaxPayment;
import com.auca.penalty.Penalty;
import com.auca.taxrefund.TaxRefund;
import com.auca.taxclearance.TaxClearance;

import com.auca.interfaces.Identifiable;
import com.auca.exceptions.*;
public class Main {

    private static final Scanner input = new Scanner(System.in);

    private static final int MAX_RECORDS = 100;

    private static IndividualTaxpayer[] individuals =
            new IndividualTaxpayer[MAX_RECORDS];

    private static CorporateTaxpayer[] companies =
            new CorporateTaxpayer[MAX_RECORDS];

    private static RevenueOfficer[] officers =
            new RevenueOfficer[MAX_RECORDS];

    private static TaxType[] taxTypes =
            new TaxType[MAX_RECORDS];

    private static TaxObligation[] obligations =
            new TaxObligation[MAX_RECORDS];

    private static TaxDeclaration[] declarations =
            new TaxDeclaration[MAX_RECORDS];

    private static TaxAssessment[] assessments =
            new TaxAssessment[MAX_RECORDS];

    private static TaxPayment[] payments =
            new TaxPayment[MAX_RECORDS];

    private static Penalty[] penalties =
            new Penalty[MAX_RECORDS];

    private static TaxRefund[] refunds =
            new TaxRefund[MAX_RECORDS];

    private static TaxClearance[] clearances =
            new TaxClearance[MAX_RECORDS];

    private static int individualCount = 0;
    private static int companyCount = 0;
    private static int officerCount = 0;
    private static int taxTypeCount = 0;
    private static int obligationCount = 0;
    private static int declarationCount = 0;
    private static int assessmentCount = 0;
    private static int paymentCount = 0;
    private static int penaltyCount = 0;
    private static int refundCount = 0;
    private static int clearanceCount = 0;

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println(" TAX ADMINISTRATION MANAGEMENT SYSTEM");
        System.out.println("======================================");

        showMenu();
    }

        private static void showMenu() {

        int choice;

        do {
            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Register Individual Taxpayer");
            System.out.println("2. Register Corporate Taxpayer");
            System.out.println("3. Register Revenue Officer");
            System.out.println("4. Register Tax Type");
            System.out.println("5. Create Tax Obligation");
            System.out.println("6. File Tax Declaration");
            System.out.println("7. Assess Declaration");
            System.out.println("8. Confirm Assessment");
            System.out.println("9. View All Records");
            System.out.println("10. View Declaration History");
            System.out.println("11. View Assessment History");
            System.out.println("12. Record Tax Payment");
            System.out.println("13. Calculate / Record Penalty");
            System.out.println("14. Request / Approve Refund");
            System.out.println("15. Request / Issue Tax Clearance");
            System.out.println("16. Search Record by ID / TIN");
            System.out.println("17. Update Eligible Record");
            System.out.println("18. View Taxpayer Statement");
            System.out.println("19. View Outstanding Balances");
            System.out.println("20. View Tax Reports");
            System.out.println("21. Demonstrate Polymorphism");
            System.out.println("0. Exit");
            System.out.println("===============================");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(input.nextLine().trim());
            } catch (java.util.NoSuchElementException e) {
                System.out.println("\nInput closed. Exiting the system.");
                break;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid menu number.");
                choice = -1;
                continue;
            }

            switch (choice) {

                case 1:
                    registerIndividualTaxpayer();
                    break;

                case 2:
                    registerCorporateTaxpayer();
                    break;

                case 3:
                registerRevenueOfficer();
                break;

                case 4:
                    registerTaxType();
                    break;

                case 5:
                    createTaxObligation();
                     break;

                case 6:
                    fileTaxDeclaration();
                    break;

                case 7:
                    assessDeclaration();
                    break;

                case 8:
                    confirmAssessment();
                    break;

                case 9:
                    viewAllRecords();
                    break;

                case 10:
                    viewDeclarationHistory();
                    break;

                case 11:
                    viewAssessmentHistory();
                    break;

                case 12:
                recordTaxPayment();
                break;

                case 13:
                    recordPenalty();
                    break;

                case 14:
    requestApproveRefund();
    break;

case 15:
    requestIssueClearance();
    break;

case 16:
    searchRecord();
    break;

case 17:
    updateEligibleRecord();
    break;

case 18:
    viewTaxpayerStatement();
    break;

case 19:
    viewOutstandingBalances();
    break;

case 20:
    viewTaxReports();
    break;

case 21:
    demonstratePolymorphism();
    break;

                case 0:
                    System.out.println("Exiting the system. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 0);

        input.close();
    }
    private static String readText(String message) {
    System.out.print(message);
    return input.nextLine().trim();
}

private static LocalDate readDate(String message) {

    while (true) {
        try {
            String value = readText(message);
            return LocalDate.parse(value);

        } catch (java.time.format.DateTimeParseException e) {
            System.out.println(
                "Invalid date. Use the format YYYY-MM-DD."
            );
        }
    }
}

private static BigDecimal readMoney(String message) {

    while (true) {
        try {
            String value = readText(message);
            return new BigDecimal(value);

        } catch (NumberFormatException e) {
            System.out.println("Invalid amount. Enter a valid number.");
        }
    }
}

private static boolean readBoolean(String message) {

    while (true) {
        String value = readText(message + " (yes/no): ");

        if (value.equalsIgnoreCase("yes")) {
            return true;
        }

        if (value.equalsIgnoreCase("no")) {
            return false;
        }

        System.out.println("Please enter yes or no.");
    }
}
private static void checkDuplicateTin(String tin)
        throws DuplicateRecordException {

    for (int i = 0; i < individualCount; i++) {
        if (individuals[i].getTin().equals(tin)) {
            throw new DuplicateRecordException(
                "This TIN is already registered."
            );
        }
    }

    for (int i = 0; i < companyCount; i++) {
        if (companies[i].getTin().equals(tin)) {
            throw new DuplicateRecordException(
                "This TIN is already registered."
            );
        }
    }
}

private static void checkDuplicatePartyId(String partyId)
        throws DuplicateRecordException {

    for (int i = 0; i < individualCount; i++) {
        if (individuals[i].getPartyId().equalsIgnoreCase(partyId)) {
            throw new DuplicateRecordException(
                "This party ID is already registered."
            );
        }
    }

    for (int i = 0; i < companyCount; i++) {
        if (companies[i].getPartyId().equalsIgnoreCase(partyId)) {
            throw new DuplicateRecordException(
                "This party ID is already registered."
            );
        }
    }

    for (int i = 0; i < officerCount; i++) {
        if (officers[i].getPartyId().equalsIgnoreCase(partyId)) {
            throw new DuplicateRecordException(
                "This party ID is already registered."
            );
        }
    }
}

private static void checkDuplicateTaxTypeId(String taxTypeId)
        throws DuplicateRecordException {

    for (int i = 0; i < taxTypeCount; i++) {
        if (taxTypes[i].getId().equalsIgnoreCase(taxTypeId)) {
            throw new DuplicateRecordException(
                "This tax type ID is already registered."
            );
        }
    }
}

private static void checkDuplicateNationalId(String nationalId)
        throws DuplicateRecordException {

    for (int i = 0; i < individualCount; i++) {
        if (individuals[i].getNationalId().equals(nationalId)) {
            throw new DuplicateRecordException(
                "This national ID is already registered."
            );
        }
    }
}
private static void registerIndividualTaxpayer() {

    System.out.println("\n===== INDIVIDUAL TAXPAYER REGISTRATION =====");

    if (individualCount >= MAX_RECORDS) {
        System.out.println("Individual taxpayer storage is full.");
        return;
    }

    try {

        String partyId = readText("Enter Party ID: ");
        checkDuplicatePartyId(partyId);
        String firstName = readText("Enter First Name: ");
        String lastName = readText("Enter Last Name: ");
        String email = readText("Enter Email: ");
        String phoneNumber = readText("Enter Phone Number: ");
        LocalDate dateOfBirth = readDate(
            "Enter Date of Birth (YYYY-MM-DD): "
        );

        String tin = readText("Enter TIN (9 digits): ");

        checkDuplicateTin(tin);

        String nationalId = readText(
            "Enter National ID (16 digits): "
        );

        checkDuplicateNationalId(nationalId);

        LocalDate registrationDate = readDate(
            "Enter Registration Date (YYYY-MM-DD): "
        );

        String district = readText("Enter District: ");
        String sector = readText("Enter Sector: ");
        String taxOffice = readText("Enter Tax Office: ");

        String taxpayerStatus = "ACTIVE";

        String occupation = readText("Enter Occupation: ");
        String businessName = readText("Enter Business Name: ");

        LocalDate businessStartDate = readDate(
            "Enter Business Start Date (YYYY-MM-DD): "
        );

        BigDecimal annualTurnover = readMoney(
            "Enter Annual Turnover: "
        );

        boolean resident = readBoolean("Is the taxpayer resident?");

        IndividualTaxpayer taxpayer = new IndividualTaxpayer(
            partyId, firstName, lastName, email, phoneNumber,
            dateOfBirth, true, tin, registrationDate, taxpayerStatus,
            district, sector, taxOffice, nationalId, occupation,
            businessName, businessStartDate, annualTurnover, resident
        );

        taxpayer.validate();

        System.out.println("\n===== REVIEW TAXPAYER DETAILS =====");
        taxpayer.printDetails();

        String confirmation = readText(
            "\nSave this taxpayer? (yes/no): "
        );

        if (!confirmation.equalsIgnoreCase("yes")) {
            System.out.println("Registration cancelled.");
            return;
        }

        individuals[individualCount] = taxpayer;
        individualCount++;

        System.out.println("\nIndividual taxpayer registered successfully!");
        System.out.println("TIN: " + taxpayer.getTin());

    } catch (DuplicateRecordException e) {

        System.out.println("Duplicate Error: " + e.getMessage());

    } catch (ValidationException e) {

        System.out.println("Validation Error: " + e.getMessage());

    } catch (Exception e) {

        System.out.println("Registration Error: " + e.getMessage());
    }
}
private static void checkDuplicateCompanyNumber(String companyNumber)
        throws DuplicateRecordException {

    for (int i = 0; i < companyCount; i++) {

        if (companies[i].getCompanyRegistrationNo()
                .equals(companyNumber)) {

            throw new DuplicateRecordException(
                "This company registration number already exists."
            );
        }
    }
}
private static void registerCorporateTaxpayer() {

    System.out.println("\n===== CORPORATE TAXPAYER REGISTRATION =====");

    if (companyCount >= MAX_RECORDS) {
        System.out.println("Corporate taxpayer storage is full.");
        return;
    }

    try {

        String partyId = readText("Enter Party ID: ");
        checkDuplicatePartyId(partyId);
        String firstName = readText("Enter Representative First Name: ");
        String lastName = readText("Enter Representative Last Name: ");
        String email = readText("Enter Company Email: ");
        String phoneNumber = readText("Enter Company Phone Number: ");

        LocalDate dateOfBirth = readDate(
            "Enter Representative Date of Birth (YYYY-MM-DD): "
        );

        String tin = readText("Enter TIN (9 digits): ");

        checkDuplicateTin(tin);

        LocalDate registrationDate = readDate(
            "Enter Tax Registration Date (YYYY-MM-DD): "
        );

        String taxpayerStatus = "ACTIVE";

        String district = readText("Enter District: ");
        String sector = readText("Enter Sector: ");
        String taxOffice = readText("Enter Tax Office: ");

        String companyRegistrationNo = readText(
            "Enter Company Registration Number: "
        );

        checkDuplicateCompanyNumber(companyRegistrationNo);

        String legalName = readText("Enter Legal Company Name: ");

        LocalDate incorporationDate = readDate(
            "Enter Incorporation Date (YYYY-MM-DD): "
        );

        String businessSector = readText("Enter Business Sector: ");

        String authorizedRepresentative = readText(
            "Enter Authorized Representative: "
        );

        BigDecimal annualTurnover = readMoney(
            "Enter Annual Turnover: "
        );

        CorporateTaxpayer company = new CorporateTaxpayer(
            partyId, firstName, lastName, email, phoneNumber,
            dateOfBirth, true, tin, registrationDate, taxpayerStatus,
            district, sector, taxOffice, companyRegistrationNo, legalName,
            incorporationDate, businessSector, authorizedRepresentative,
            annualTurnover
        );

        company.validate();

        System.out.println("\n===== REVIEW COMPANY DETAILS =====");
        company.printDetails();

        String confirmation = readText(
            "\nSave this company? (yes/no): "
        );

        if (!confirmation.equalsIgnoreCase("yes")) {
            System.out.println("Company registration cancelled.");
            return;
        }

        companies[companyCount] = company;
        companyCount++;

        System.out.println(
            "\nCorporate taxpayer registered successfully!"
        );

        System.out.println("Company TIN: " + company.getTin());

    } catch (DuplicateRecordException e) {

        System.out.println("Duplicate Error: " + e.getMessage());

    } catch (ValidationException e) {

        System.out.println("Validation Error: " + e.getMessage());

    } catch (Exception e) {

        System.out.println("Registration Error: " + e.getMessage());
    }
}
private static void checkDuplicateStaffNumber(String staffNumber)
        throws DuplicateRecordException {

    for (int i = 0; i < officerCount; i++) {

        if (officers[i].getStaffNumber().equals(staffNumber)) {

            throw new DuplicateRecordException(
                "This staff number is already registered."
            );
        }
    }
}
private static void registerRevenueOfficer() {

    System.out.println("\n===== REVENUE OFFICER REGISTRATION =====");

    if (officerCount >= MAX_RECORDS) {
        System.out.println("Officer storage is full.");
        return;
    }

    try {

        String partyId = readText("Enter Party ID: ");
        checkDuplicatePartyId(partyId);
        String firstName = readText("Enter First Name: ");
        String lastName = readText("Enter Last Name: ");
        String email = readText("Enter Email: ");
        String phoneNumber = readText("Enter Phone Number: ");

        LocalDate dateOfBirth = readDate(
            "Enter Date of Birth (YYYY-MM-DD): "
        );

        String staffNumber = readText("Enter Staff Number: ");

        checkDuplicateStaffNumber(staffNumber);

        String department = readText("Enter Department: ");
        String role = readText("Enter Role: ");

        LocalDate hireDate = readDate(
            "Enter Hire Date (YYYY-MM-DD): "
        );

        BigDecimal approvalLimit = readMoney(
            "Enter Approval Limit: "
        );

        boolean active = readBoolean("Is the officer active?");

        RevenueOfficer officer = new RevenueOfficer(
            partyId, firstName, lastName, email, phoneNumber,
            dateOfBirth, active, staffNumber, department, role,
            hireDate, approvalLimit, active
        );

        officer.validate();

        System.out.println("\n===== REVIEW OFFICER DETAILS =====");
        officer.printDetails();

        String confirmation = readText(
            "\nSave this officer? (yes/no): "
        );

        if (!confirmation.equalsIgnoreCase("yes")) {
            System.out.println("Officer registration cancelled.");
            return;
        }

        officers[officerCount] = officer;
        officerCount++;

        System.out.println(
            "\nRevenue officer registered successfully!"
        );

        System.out.println("Staff Number: " + officer.getStaffNumber());

    } catch (DuplicateRecordException e) {

        System.out.println("Duplicate Error: " + e.getMessage());

    } catch (ValidationException e) {

        System.out.println("Validation Error: " + e.getMessage());

    } catch (Exception e) {

        System.out.println("Registration Error: " + e.getMessage());
    }
}
private static void checkDuplicateTaxCode(String taxCode)
        throws DuplicateRecordException {

    for (int i = 0; i < taxTypeCount; i++) {

        if (taxTypes[i].getTaxCode().equalsIgnoreCase(taxCode)) {

            throw new DuplicateRecordException(
                "This tax code is already registered."
            );
        }
    }
}
private static void registerTaxType() {

    System.out.println("\n===== TAX TYPE REGISTRATION =====");

    if (taxTypeCount >= MAX_RECORDS) {
        System.out.println("Tax type storage is full.");
        return;
    }

    try {

        String taxTypeId = readText("Enter Tax Type ID: ");
        checkDuplicateTaxTypeId(taxTypeId);

        String taxCode = readText(
            "Enter Tax Code (example: VAT): "
        ).toUpperCase();

        checkDuplicateTaxCode(taxCode);

        String taxName = readText("Enter Tax Name: ");

        BigDecimal rate = readMoney(
            "Enter Tax Rate (%): "
        );

        System.out.println("\nAvailable Filing Frequencies:");
        System.out.println("1. MONTHLY");
        System.out.println("2. QUARTERLY");
        System.out.println("3. ANNUAL");

        String filingFrequency;

        while (true) {

            String frequencyChoice = readText(
                "Choose filing frequency (1-3): "
            );

            switch (frequencyChoice) {

                case "1":
                    filingFrequency = "MONTHLY";
                    break;

                case "2":
                    filingFrequency = "QUARTERLY";
                    break;

                case "3":
                    filingFrequency = "ANNUAL";
                    break;

                default:
                    System.out.println(
                        "Invalid choice. Select 1, 2, or 3."
                    );
                    continue;
            }

            break;
        }

        boolean active = true;

        TaxType taxType = new TaxType(
            taxTypeId,
            taxCode,
            taxName,
            rate,
            filingFrequency,
            active
        );

        taxType.validate();

        System.out.println("\n===== REVIEW TAX TYPE =====");
        taxType.printDetails();

        String confirmation = readText(
            "\nSave this tax type? (yes/no): "
        );

        if (!confirmation.equalsIgnoreCase("yes")) {
            System.out.println("Tax type registration cancelled.");
            return;
        }

        taxTypes[taxTypeCount] = taxType;
        taxTypeCount++;

        System.out.println("\nTax type registered successfully!");
        System.out.println("Tax Code: " + taxType.getTaxCode());

    } catch (DuplicateRecordException e) {

        System.out.println("Duplicate Error: " + e.getMessage());

    } catch (ValidationException e) {

        System.out.println("Validation Error: " + e.getMessage());

    } catch (Exception e) {

        System.out.println("Registration Error: " + e.getMessage());
    }
}
private static RegisteredTaxpayer findTaxpayerByTin(String tin)
        throws RecordNotFoundException {

    for (int i = 0; i < individualCount; i++) {
        if (individuals[i].getTin().equals(tin)) {
            return individuals[i];
        }
    }

    for (int i = 0; i < companyCount; i++) {
        if (companies[i].getTin().equals(tin)) {
            return companies[i];
        }
    }

    throw new RecordNotFoundException(
            "No taxpayer found with TIN: " + tin
    );
}

private static TaxType findTaxTypeByCode(String taxCode)
        throws RecordNotFoundException {

    for (int i = 0; i < taxTypeCount; i++) {
        if (taxTypes[i].getTaxCode().equalsIgnoreCase(taxCode)) {
            return taxTypes[i];
        }
    }

    throw new RecordNotFoundException(
            "No tax type found with code: " + taxCode
    );
}

private static void checkDuplicateObligationId(String obligationId)
        throws DuplicateRecordException {

    for (int i = 0; i < obligationCount; i++) {
        if (obligations[i].getId().equalsIgnoreCase(obligationId)) {
            throw new DuplicateRecordException(
                    "An obligation with this ID already exists."
            );
        }
    }
}
private static void checkOverlappingObligation(
        RegisteredTaxpayer taxpayer,
        TaxType taxType,
        LocalDate newStart,
        LocalDate newEnd
) throws InvalidTaxPeriodException {

    for (int i = 0; i < obligationCount; i++) {

        TaxObligation existing = obligations[i];

        boolean sameTaxpayer =
                existing.getTaxpayer().getTin().equals(taxpayer.getTin());

        boolean sameTaxType =
                existing.getTaxType().getTaxCode()
                        .equalsIgnoreCase(taxType.getTaxCode());

        boolean periodsOverlap =
                !newStart.isAfter(existing.getPeriodEnd())
                && !existing.getPeriodStart().isAfter(newEnd);

        if (sameTaxpayer && sameTaxType && periodsOverlap) {
            throw new InvalidTaxPeriodException(
                    "This period overlaps with an existing obligation: "
                    + existing.getId()
            );
        }
    }
}
private static void createTaxObligation() {

    try {
        if (obligationCount >= MAX_RECORDS) {
            System.out.println("Obligation storage is full.");
            return;
        }

        System.out.println("\n========== CREATE TAX OBLIGATION ==========");

        String obligationId = readText("Enter obligation ID: ");
        checkDuplicateObligationId(obligationId);

        String tin = readText("Enter taxpayer TIN: ");
        RegisteredTaxpayer taxpayer = findTaxpayerByTin(tin);

        if (!taxpayer.isActive()) {
            throw new PrerequisiteMissingException(
                    "The taxpayer is not active."
            );
        }

        String taxCode = readText("Enter tax code: ");
        TaxType taxType = findTaxTypeByCode(taxCode);

        if (!taxType.isActive()) {
            throw new PrerequisiteMissingException(
                    "The selected tax type is inactive."
            );
        }

        LocalDate periodStart = readDate(
                "Enter period start date (YYYY-MM-DD): "
        );

        LocalDate periodEnd = readDate(
                "Enter period end date (YYYY-MM-DD): "
        );

        LocalDate dueDate = readDate(
                "Enter payment due date (YYYY-MM-DD): "
        );

        if (periodStart.isAfter(periodEnd)) {
            throw new InvalidTaxPeriodException(
                    "Period start date cannot be after period end date."
            );
        }

        if (dueDate.isBefore(periodEnd)) {
            throw new InvalidTaxPeriodException(
                    "Due date cannot be before the period end date."
            );
        }

        checkOverlappingObligation(
                taxpayer,
                taxType,
                periodStart,
                periodEnd
        );

        TaxObligation obligation = new TaxObligation(
                obligationId,
                taxpayer,
                taxType,
                periodStart,
                periodEnd,
                dueDate
        );

        obligation.validate();

        System.out.println("\n========== REVIEW OBLIGATION ==========");
        obligation.printDetails();

        boolean confirm = readBoolean(
                "Do you want to save this obligation?"
        );

        if (!confirm) {
            System.out.println("Operation cancelled. Nothing was saved.");
            return;
        }

        obligations[obligationCount] = obligation;
        obligationCount++;

        System.out.println("\nTax obligation created successfully!");

    } catch (RecordNotFoundException
             | DuplicateRecordException
             | PrerequisiteMissingException
             | InvalidTaxPeriodException
             | ValidationException e) {

        System.out.println("Unable to create obligation: " + e.getMessage());

    } catch (Exception e) {
        System.out.println("An unexpected error occurred: " + e.getMessage());
    }
}
private static TaxObligation findObligationById(String id)
        throws RecordNotFoundException {

    for (int i = 0; i < obligationCount; i++) {
        if (obligations[i].getId().equalsIgnoreCase(id)) {
            return obligations[i];
        }
    }

    throw new RecordNotFoundException(
            "No obligation found with ID: " + id
    );
}
private static void checkExistingDeclaration(TaxObligation obligation)
        throws DuplicateRecordException {

    for (int i = 0; i < declarationCount; i++) {

        TaxDeclaration existing = declarations[i];

        if (existing.getObligation().getId()
                .equalsIgnoreCase(obligation.getId())
                && existing.isActive()) {

            throw new DuplicateRecordException(
                    "An active declaration already exists for this obligation."
            );
        }
    }
}
private static void checkDuplicateDeclarationId(String id)
        throws DuplicateRecordException {

    for (int i = 0; i < declarationCount; i++) {
        if (declarations[i].getId().equalsIgnoreCase(id)) {
            throw new DuplicateRecordException(
                    "A declaration with this ID already exists."
            );
        }
    }
}
private static void fileTaxDeclaration() {

    try {
        if (declarationCount >= MAX_RECORDS) {
            System.out.println("Declaration storage is full.");
            return;
        }

        System.out.println("\n========== FILE TAX DECLARATION ==========");

        String declarationId = readText("Enter declaration ID: ");

        checkDuplicateDeclarationId(declarationId);

        String obligationId = readText("Enter obligation ID: ");

        TaxObligation obligation = findObligationById(obligationId);

        if (!obligation.isActive()) {
            throw new PrerequisiteMissingException(
                    "This obligation is not active."
            );
        }

        checkExistingDeclaration(obligation);

        LocalDate filingDate = readDate(
                "Enter filing date (YYYY-MM-DD): "
        );

        BigDecimal taxableAmount = readMoney(
                "Enter taxable amount (RWF): "
        );

        BigDecimal declaredTax = readMoney(
                "Enter declared tax (RWF): "
        );

        String status;

        if (filingDate.isAfter(obligation.getDueDate())) {
            status = "LATE";
        } else {
            status = "SUBMITTED";
        }

        TaxDeclaration declaration = new TaxDeclaration(
                declarationId,
                obligation,
                filingDate,
                taxableAmount,
                declaredTax,
                status
        );

        BigDecimal expectedTax = declaration.calculateExpectedTax();

        System.out.println("\n========== TAX CALCULATION ==========");
        System.out.println("Taxable amount: " + taxableAmount);
        System.out.println("Tax rate: " +
                obligation.getTaxType().getRate() + "%");
        System.out.println("Expected tax: " + expectedTax);
        System.out.println("Declared tax: " + declaredTax);
        System.out.println("Filing status: " + status);

        declaration.validate();

        System.out.println("\n========== REVIEW DECLARATION ==========");
        declaration.printDetails();

        boolean confirm = readBoolean(
                "Do you want to submit this declaration?"
        );

        if (!confirm) {
            System.out.println(
                    "Operation cancelled. Nothing was saved."
            );
            return;
        }

        declarations[declarationCount] = declaration;
        declarationCount++;

        System.out.println("\nTax declaration submitted successfully!");

    } catch (RecordNotFoundException
             | DuplicateRecordException
             | PrerequisiteMissingException
             | ValidationException e) {

        System.out.println(
                "Unable to submit declaration: " + e.getMessage()
        );

    } catch (Exception e) {
        System.out.println(
                "An unexpected error occurred: " + e.getMessage()
        );
    }
}
private static TaxDeclaration findDeclarationById(String id)
        throws RecordNotFoundException {

    for (int i = 0; i < declarationCount; i++) {
        if (declarations[i].getId().equalsIgnoreCase(id)) {
            return declarations[i];
        }
    }

    throw new RecordNotFoundException(
            "No declaration found with ID: " + id
    );
}
private static void checkDuplicateAssessmentId(String id)
        throws DuplicateRecordException {

    for (int i = 0; i < assessmentCount; i++) {
        if (assessments[i].getId().equalsIgnoreCase(id)) {
            throw new DuplicateRecordException(
                    "An assessment with this ID already exists."
            );
        }
    }
}
private static void checkExistingAssessment(TaxDeclaration declaration)
        throws DuplicateRecordException {

    for (int i = 0; i < assessmentCount; i++) {

        if (assessments[i].getDeclaration().getId()
                .equalsIgnoreCase(declaration.getId())
                && !"CANCELLED".equals(assessments[i].getStatus())) {

            throw new DuplicateRecordException(
                    "An assessment already exists for this declaration."
            );
        }
    }
}
private static void assessDeclaration() {

    try {
        if (assessmentCount >= MAX_RECORDS) {
            System.out.println("Assessment storage is full.");
            return;
        }

        System.out.println("\n========== ASSESS TAX DECLARATION ==========");

        String assessmentId = readText("Enter assessment ID: ");

        checkDuplicateAssessmentId(assessmentId);

        String declarationId = readText("Enter declaration ID: ");

        TaxDeclaration declaration = findDeclarationById(declarationId);

        if ("REJECTED".equals(declaration.getStatus())) {
            throw new PrerequisiteMissingException(
                    "A rejected declaration cannot be assessed."
            );
        }

        checkExistingAssessment(declaration);

        BigDecimal assessedTax = readMoney(
                "Enter assessed tax amount (RWF): "
        );

        BigDecimal adjustmentAmount = readMoney(
                "Enter adjustment amount (RWF): "
        );

        String adjustmentReason = "";

        if (adjustmentAmount.compareTo(BigDecimal.ZERO) != 0) {
            adjustmentReason = readText(
                    "Enter reason for adjustment: "
            );

            if (adjustmentReason.isBlank()) {
                throw new ValidationException(
                        "An adjustment reason is required."
                );
            }
        }

        LocalDate assessmentDate = LocalDate.now();

        TaxAssessment assessment = new TaxAssessment(
                assessmentId,
                declaration,
                assessedTax,
                adjustmentAmount,
                assessmentDate,
                "DRAFT",
                adjustmentReason
        );

        BigDecimal total = assessment.getAssessmentTotal();

        System.out.println("\n========== ASSESSMENT CALCULATION ==========");
        System.out.println("Declaration ID: " + declaration.getId());
        System.out.println("Declared tax: " + declaration.getDeclaredTax());
        System.out.println("Assessed tax: " + assessedTax);
        System.out.println("Adjustment: " + adjustmentAmount);
        System.out.println("Adjustment reason: " +
                (adjustmentReason.isBlank()
                        ? "None" : adjustmentReason));
        System.out.println("Total assessed tax: " + total);

        assessment.validate();

        System.out.println("\n========== REVIEW ASSESSMENT ==========");
        assessment.printDetails();

        boolean confirm = readBoolean(
                "Do you want to save this assessment?"
        );

        if (!confirm) {
            System.out.println(
                    "Operation cancelled. Nothing was saved."
            );
            return;
        }

        assessments[assessmentCount] = assessment;
        assessmentCount++;

        System.out.println("\nTax assessment created successfully!");
        System.out.println("Current status: " + assessment.getStatus());

    } catch (RecordNotFoundException
             | DuplicateRecordException
             | PrerequisiteMissingException
             | ValidationException e) {

        System.out.println(
                "Unable to create assessment: " + e.getMessage()
        );

    } catch (Exception e) {
        System.out.println(
                "An unexpected error occurred: " + e.getMessage()
        );
    }
}
private static TaxAssessment findAssessmentById(String id)
        throws RecordNotFoundException {

    for (int i = 0; i < assessmentCount; i++) {
        if (assessments[i].getId().equalsIgnoreCase(id)) {
            return assessments[i];
        }
    }

    throw new RecordNotFoundException(
            "No assessment found with ID: " + id
    );
}
private static void confirmAssessment() {

    try {
        System.out.println("\n========== CONFIRM ASSESSMENT ==========");

        String assessmentId = readText(
                "Enter assessment ID: "
        );

        TaxAssessment assessment =
                findAssessmentById(assessmentId);

        if (!"DRAFT".equals(assessment.getStatus())) {
            throw new InvalidStatusTransitionException(
                    "Only DRAFT assessments can be confirmed. "
                    + "Current status: " + assessment.getStatus()
            );
        }

        assessment.validate();

        System.out.println("\n========== ASSESSMENT DETAILS ==========");
        assessment.printDetails();

        System.out.println(
                "Total assessed tax: "
                + assessment.getAssessmentTotal()
        );

        boolean confirm = readBoolean(
                "Are you sure you want to confirm this assessment?"
        );

        if (!confirm) {
            System.out.println(
                    "Operation cancelled. Assessment remains unchanged."
            );
            return;
        }

        assessment.confirm();

        System.out.println("\nAssessment confirmed successfully!");
        System.out.println("New status: " + assessment.getStatus());

    } catch (RecordNotFoundException
             | InvalidStatusTransitionException
             | ValidationException e) {

        System.out.println(
                "Unable to confirm assessment: " + e.getMessage()
        );

    } catch (Exception e) {
        System.out.println(
                "An unexpected error occurred: " + e.getMessage()
        );
    }
}
private static void displayRecord(Identifiable record) {

    if (record != null) {
        System.out.println("-----------------------------------");
        System.out.println("ID: " + record.getId());
        System.out.println("Name: " + record.getDisplayName());
        System.out.println("Active: " + record.isActive());
    }
}
private static void viewAllRecords() {

    System.out.println("\n========== ALL SYSTEM RECORDS ==========");

    System.out.println("\n--- INDIVIDUAL TAXPAYERS ---");

    if (individualCount == 0) {
        System.out.println("No individual taxpayers registered.");
    } else {
        for (int i = 0; i < individualCount; i++) {
            displayRecord(individuals[i]);
        }
    }

    System.out.println("\n--- CORPORATE TAXPAYERS ---");

    if (companyCount == 0) {
        System.out.println("No companies registered.");
    } else {
        for (int i = 0; i < companyCount; i++) {
            displayRecord(companies[i]);
        }
    }

    System.out.println("\n--- REVENUE OFFICERS ---");

    if (officerCount == 0) {
        System.out.println("No revenue officers registered.");
    } else {
        for (int i = 0; i < officerCount; i++) {
            displayRecord(officers[i]);
        }
    }

    System.out.println("\n--- TAX TYPES ---");

    if (taxTypeCount == 0) {
        System.out.println("No tax types registered.");
    } else {
        for (int i = 0; i < taxTypeCount; i++) {
            displayRecord(taxTypes[i]);
        }
    }

    System.out.println("\n--- TAX OBLIGATIONS ---");

    if (obligationCount == 0) {
        System.out.println("No tax obligations created.");
    } else {
        for (int i = 0; i < obligationCount; i++) {
            obligations[i].printDetails();
        }
    }

    System.out.println("\n--- TAX DECLARATIONS ---");

    if (declarationCount == 0) {
        System.out.println("No tax declarations filed.");
    } else {
        for (int i = 0; i < declarationCount; i++) {
            declarations[i].printDetails();
        }
    }

    System.out.println("\n--- TAX ASSESSMENTS ---");

    if (assessmentCount == 0) {
        System.out.println("No assessments created.");
    } else {
        for (int i = 0; i < assessmentCount; i++) {
            assessments[i].printDetails();
        }
    }

    System.out.println("\n--- TAX PAYMENTS ---");

    if (paymentCount == 0) {
        System.out.println("No payments recorded.");
    } else {
        for (int i = 0; i < paymentCount; i++) {
            payments[i].printDetails();
        }
    }

    System.out.println("\n--- PENALTIES ---");

    if (penaltyCount == 0) {
        System.out.println("No penalties recorded.");
    } else {
        for (int i = 0; i < penaltyCount; i++) {
            penalties[i].printDetails();
        }
    }

    System.out.println("\n--- TAX REFUNDS ---");

    if (refundCount == 0) {
        System.out.println("No refunds recorded.");
    } else {
        for (int i = 0; i < refundCount; i++) {
            refunds[i].printDetails();
        }
    }

    System.out.println("\n--- TAX CLEARANCES ---");

    if (clearanceCount == 0) {
        System.out.println("No tax clearances recorded.");
    } else {
        for (int i = 0; i < clearanceCount; i++) {
            clearances[i].printDetails();
        }
    }

    System.out.println("\n========== END OF RECORDS ==========");
}
private static void viewDeclarationHistory() {

    try {
        System.out.println("\n========== DECLARATION HISTORY ==========");

        String tin = readText("Enter taxpayer TIN: ");

        RegisteredTaxpayer taxpayer = findTaxpayerByTin(tin);

        System.out.println("\nTaxpayer: " + taxpayer.getDisplayName());
        System.out.println("TIN: " + taxpayer.getTin());

        int found = 0;

        System.out.println("\n========== DECLARATIONS ==========");

        for (int i = 0; i < declarationCount; i++) {

            TaxDeclaration declaration = declarations[i];

            RegisteredTaxpayer declarationTaxpayer =
                    declaration.getObligation().getTaxpayer();

            if (declarationTaxpayer.getTin().equalsIgnoreCase(tin)) {

                System.out.println("\nDeclaration " + (++found));
                declaration.printDetails();

                System.out.println(
                        "Obligation ID: "
                        + declaration.getObligation().getId()
                );

                System.out.println(
                        "Tax type: "
                        + declaration.getObligation()
                                .getTaxType().getTaxName()
                );
            }
        }

        if (found == 0) {
            System.out.println(
                    "No declarations found for this taxpayer."
            );
        } else {
            System.out.println("\nTotal declarations found: " + found);
        }

    } catch (RecordNotFoundException e) {

        System.out.println("Error: " + e.getMessage());

    } catch (Exception e) {

        System.out.println(
                "An unexpected error occurred: " + e.getMessage()
        );
    }
}
private static void viewAssessmentHistory() {

    try {
        System.out.println("\n========== ASSESSMENT HISTORY ==========");

        String tin = readText("Enter taxpayer TIN: ");

        RegisteredTaxpayer taxpayer = findTaxpayerByTin(tin);

        System.out.println("\nTaxpayer: " + taxpayer.getDisplayName());
        System.out.println("TIN: " + taxpayer.getTin());

        int found = 0;

        System.out.println("\n========== ASSESSMENTS ==========");

        for (int i = 0; i < assessmentCount; i++) {

            TaxAssessment assessment = assessments[i];

            TaxDeclaration declaration =
                    assessment.getDeclaration();

            TaxObligation obligation =
                    declaration.getObligation();

            RegisteredTaxpayer assessmentTaxpayer =
                    obligation.getTaxpayer();

            if (assessmentTaxpayer.getTin().equalsIgnoreCase(tin)) {

                found++;

                System.out.println("\nAssessment " + found);

                assessment.printDetails();

                System.out.println(
                        "Declaration ID: " + declaration.getId()
                );

                System.out.println(
                        "Obligation ID: " + obligation.getId()
                );

                System.out.println(
                        "Tax type: " + obligation.getTaxType().getTaxName()
                );

                System.out.println(
                        "Assessment total: "
                        + assessment.getAssessmentTotal()
                );
            }
        }

        if (found == 0) {
            System.out.println(
                    "No assessments found for this taxpayer."
            );
        } else {
            System.out.println(
                    "\nTotal assessments found: " + found
            );
        }

    } catch (RecordNotFoundException e) {

        System.out.println("Error: " + e.getMessage());

    } catch (Exception e) {

        System.out.println(
                "An unexpected error occurred: " + e.getMessage()
        );
    }
}
private static void checkDuplicatePaymentReference(String reference)
        throws DuplicateRecordException {

    for (int i = 0; i < paymentCount; i++) {

        if (payments[i].getPaymentReference()
                .equalsIgnoreCase(reference)) {

            throw new DuplicateRecordException(
                    "This payment reference already exists."
            );
        }
    }
}
private static void checkDuplicatePaymentId(String id)
        throws DuplicateRecordException {

    for (int i = 0; i < paymentCount; i++) {

        if (payments[i].getId().equalsIgnoreCase(id)) {
            throw new DuplicateRecordException(
                    "This payment ID already exists."
            );
        }
    }
}
private static BigDecimal calculateOutstandingBalance(
        TaxAssessment assessment) {

    BigDecimal total = assessment.getAssessmentTotal();

    String obligationId = assessment.getDeclaration()
            .getObligation().getId();

    for (int i = 0; i < penaltyCount; i++) {

        Penalty penalty = penalties[i];

        if (penalty.getObligation().getId()
                .equalsIgnoreCase(obligationId)) {

            total = total.add(penalty.getPenaltyAmount());
        }
    }

    for (int i = 0; i < paymentCount; i++) {

        TaxPayment payment = payments[i];

        if (payment.getAssessment().getId()
                .equalsIgnoreCase(assessment.getId())) {

            total = total.subtract(payment.getAmount());
        }
    }

    return total;
}
private static void recordTaxPayment() {

    try {
        if (paymentCount >= MAX_RECORDS) {
            System.out.println("Payment storage is full.");
            return;
        }

        System.out.println("\n========== RECORD TAX PAYMENT ==========");

        String paymentId = readText("Enter payment ID: ");

        checkDuplicatePaymentId(paymentId);

        String assessmentId = readText("Enter assessment ID: ");

        TaxAssessment assessment =
                findAssessmentById(assessmentId);

        if (!"CONFIRMED".equals(assessment.getStatus())) {
            throw new PrerequisiteMissingException(
                    "Payments are only allowed for CONFIRMED assessments."
            );
        }

        String paymentReference = readText(
                "Enter payment reference: "
        );

        checkDuplicatePaymentReference(paymentReference);

        BigDecimal amount = readMoney(
                "Enter payment amount (RWF): "
        );

        LocalDate paymentDate = readDate(
                "Enter payment date (YYYY-MM-DD): "
        );

        System.out.println("\nPayment methods:");
        System.out.println("1. CASH");
        System.out.println("2. BANK");
        System.out.println("3. MOBILE MONEY");

        String paymentMethod;

        while (true) {
            String choice = readText("Choose payment method: ");

            switch (choice) {
                case "1":
                    paymentMethod = "CASH";
                    break;
                case "2":
                    paymentMethod = "BANK";
                    break;
                case "3":
                    paymentMethod = "MOBILE MONEY";
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
                    continue;
            }

            break;
        }

        BigDecimal outstandingBalance =
                calculateOutstandingBalance(assessment);

        System.out.println("\n========== PAYMENT CALCULATION ==========");
        System.out.println(
                "Assessment total: "
                + assessment.getAssessmentTotal()
        );

        System.out.println(
                "Outstanding balance: " + outstandingBalance
        );

        System.out.println("Payment amount: " + amount);

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValidationException(
                    "Payment amount must be greater than zero."
            );
        }

        if (amount.compareTo(outstandingBalance) > 0) {

            BigDecimal excess = amount.subtract(
                    outstandingBalance.max(BigDecimal.ZERO)
            );

            System.out.println(
                    "\nThis payment exceeds the outstanding balance by "
                    + excess + "."
            );
            System.out.println(
                    "The excess will be recorded as an overpayment "
                    + "that can be refunded."
            );

            if (!readBoolean("Continue with this payment?")) {
                System.out.println(
                        "Operation cancelled. Nothing was saved."
                );
                return;
            }
        }

        TaxPayment payment = new TaxPayment(
                paymentId,
                assessment,
                paymentReference,
                amount,
                paymentDate,
                paymentMethod
        );

        payment.validate();

        BigDecimal remainingBalance =
                outstandingBalance.subtract(amount);

        System.out.println("\n========== REVIEW PAYMENT ==========");
        payment.printDetails();

        System.out.println(
                "Remaining balance after payment: "
                + remainingBalance
        );

        boolean confirm = readBoolean(
                "Do you want to save this payment?"
        );

        if (!confirm) {
            System.out.println(
                    "Operation cancelled. Nothing was saved."
            );
            return;
        }

        payments[paymentCount] = payment;
        paymentCount++;

        System.out.println("\nPayment recorded successfully!");

        if (remainingBalance.signum() < 0) {
            System.out.println("Assessment is fully paid.");
            System.out.println(
                    "Overpayment: " + remainingBalance.negate()
            );
        } else if (remainingBalance.signum() == 0) {
            System.out.println("Assessment is fully paid.");
        } else {
            System.out.println(
                    "Remaining balance: " + remainingBalance
            );
        }

    } catch (RecordNotFoundException
             | DuplicateRecordException
             | PrerequisiteMissingException
             | ValidationException e) {

        System.out.println(
                "Unable to record payment: " + e.getMessage()
        );

    } catch (Exception e) {

        System.out.println(
                "An unexpected error occurred: " + e.getMessage()
        );
    }
}
private static RevenueOfficer findOfficerByStaffNumber(String staffNumber)
        throws RecordNotFoundException {

    for (int i = 0; i < officerCount; i++) {
        if (officers[i].getStaffNumber().equalsIgnoreCase(staffNumber)) {
            return officers[i];
        }
    }

    throw new RecordNotFoundException(
            "Revenue officer not found: " + staffNumber
    );
}
private static void checkDuplicateRefundId(String id)
        throws DuplicateRecordException {

    for (int i = 0; i < refundCount; i++) {
        if (refunds[i].getId().equalsIgnoreCase(id)) {
            throw new DuplicateRecordException(
                    "Refund ID already exists."
            );
        }
    }
}

private static void checkDuplicateClearanceId(String id)
        throws DuplicateRecordException {

    for (int i = 0; i < clearanceCount; i++) {
        if (clearances[i].getId().equalsIgnoreCase(id)) {
            throw new DuplicateRecordException(
                    "Clearance ID already exists."
            );
        }
    }
}
private static BigDecimal calculateTotalPenalties(
        TaxAssessment assessment) {

    BigDecimal total = BigDecimal.ZERO;

    String obligationId = assessment.getDeclaration()
            .getObligation().getId();

    for (int i = 0; i < penaltyCount; i++) {
        if (penalties[i].getObligation().getId()
                .equalsIgnoreCase(obligationId)) {

            total = total.add(penalties[i].getPenaltyAmount());
        }
    }

    return total;
}

private static BigDecimal calculateTotalPayments(
        TaxAssessment assessment) {

    BigDecimal total = BigDecimal.ZERO;

    for (int i = 0; i < paymentCount; i++) {
        if (payments[i].getAssessment().getId()
                .equalsIgnoreCase(assessment.getId())) {

            total = total.add(payments[i].getAmount());
        }
    }

    return total;
}
private static BigDecimal calculateApprovedRefunds(
        TaxAssessment assessment) {

    BigDecimal total = BigDecimal.ZERO;

    for (int i = 0; i < refundCount; i++) {
        if (refunds[i].getAssessment().getId()
                .equalsIgnoreCase(assessment.getId())
                && "APPROVED".equals(refunds[i].getStatus())) {

            total = total.add(refunds[i].getRequestedAmount());
        }
    }

    return total;
}
private static BigDecimal calculateOverpayment(
        TaxAssessment assessment) {

    BigDecimal amountDue = assessment.getAssessmentTotal()
            .add(calculateTotalPenalties(assessment));

    BigDecimal amountPaid = calculateTotalPayments(assessment);

    BigDecimal overpayment = amountPaid.subtract(amountDue)
            .subtract(calculateApprovedRefunds(assessment));

    return overpayment.max(BigDecimal.ZERO);
}
private static void checkPendingRefund(TaxAssessment assessment)
        throws DuplicateRecordException {

    for (int i = 0; i < refundCount; i++) {
        if (refunds[i].getAssessment().getId()
                .equalsIgnoreCase(assessment.getId())
                && "PENDING".equals(refunds[i].getStatus())) {

            throw new DuplicateRecordException(
                    "A pending refund already exists for this assessment."
            );
        }
    }
}
private static void checkDuplicatePenaltyId(String id)
        throws DuplicateRecordException {

    for (int i = 0; i < penaltyCount; i++) {
        if (penalties[i].getId().equalsIgnoreCase(id)) {
            throw new DuplicateRecordException(
                    "A penalty with this ID already exists."
            );
        }
    }
}

private static void checkExistingPenalty(
        TaxObligation obligation, String penaltyType)
        throws DuplicateRecordException {

    for (int i = 0; i < penaltyCount; i++) {
        if (penalties[i].getObligation().getId()
                .equalsIgnoreCase(obligation.getId())
                && penalties[i].getPenaltyType().equals(penaltyType)) {

            throw new DuplicateRecordException(
                    "A " + penaltyType
                    + " penalty already exists for this obligation."
            );
        }
    }
}

private static TaxDeclaration findDeclarationForObligation(
        TaxObligation obligation) throws PrerequisiteMissingException {

    for (int i = 0; i < declarationCount; i++) {
        if (declarations[i].getObligation().getId()
                .equalsIgnoreCase(obligation.getId())
                && declarations[i].isActive()) {

            return declarations[i];
        }
    }

    throw new PrerequisiteMissingException(
            "No declaration has been filed for this obligation."
    );
}

private static TaxAssessment findConfirmedAssessmentForObligation(
        TaxObligation obligation) throws PrerequisiteMissingException {

    for (int i = 0; i < assessmentCount; i++) {
        if ("CONFIRMED".equals(assessments[i].getStatus())
                && assessments[i].getDeclaration().getObligation().getId()
                        .equalsIgnoreCase(obligation.getId())) {

            return assessments[i];
        }
    }

    throw new PrerequisiteMissingException(
            "No confirmed assessment exists for this obligation."
    );
}

private static void recordPenalty() {

    try {
        if (penaltyCount >= MAX_RECORDS) {
            System.out.println("Penalty storage is full.");
            return;
        }

        System.out.println("\n========== CALCULATE / RECORD PENALTY ==========");

        String penaltyId = readText("Enter penalty ID: ");
        checkDuplicatePenaltyId(penaltyId);

        String obligationId = readText("Enter obligation ID: ");
        TaxObligation obligation = findObligationById(obligationId);

        System.out.println("\nPenalty types:");
        System.out.println("1. LATE_FILING");
        System.out.println("2. LATE_PAYMENT");

        String penaltyType;

        while (true) {
            String choice = readText("Choose penalty type: ");

            if (choice.equals("1")) {
                penaltyType = "LATE_FILING";
                break;
            }

            if (choice.equals("2")) {
                penaltyType = "LATE_PAYMENT";
                break;
            }

            System.out.println("Invalid choice. Select 1 or 2.");
        }

        checkExistingPenalty(obligation, penaltyType);

        BigDecimal baseAmount;

        if (penaltyType.equals("LATE_FILING")) {

            TaxDeclaration declaration =
                    findDeclarationForObligation(obligation);

            if (!"LATE".equals(declaration.getStatus())) {
                throw new PrerequisiteMissingException(
                        "The declaration was not filed late."
                );
            }

            baseAmount = declaration.getDeclaredTax();

        } else {

            TaxAssessment assessment =
                    findConfirmedAssessmentForObligation(obligation);

            if (!obligation.getDueDate().isBefore(LocalDate.now())) {
                throw new PrerequisiteMissingException(
                        "The obligation is not overdue yet."
                );
            }

            baseAmount = assessment.getAssessmentTotal()
                    .subtract(calculateTotalPayments(assessment));

            if (baseAmount.signum() <= 0) {
                throw new PrerequisiteMissingException(
                        "There is no unpaid tax on this obligation."
                );
            }
        }

        BigDecimal penaltyRate = readMoney("Enter penalty rate (%): ");

        Penalty penalty = new Penalty(
                penaltyId,
                obligation,
                penaltyType,
                baseAmount,
                penaltyRate
        );

        System.out.println("\n========== PENALTY CALCULATION ==========");
        System.out.println("Penalty type: " + penaltyType);
        System.out.println("Base amount: " + baseAmount);
        System.out.println("Penalty rate: " + penaltyRate + "%");
        System.out.println("Penalty amount: " + penalty.getPenaltyAmount());

        penalty.validate();

        System.out.println("\n========== REVIEW PENALTY ==========");
        penalty.printDetails();

        if (!readBoolean("Do you want to save this penalty?")) {
            System.out.println("Operation cancelled. Nothing was saved.");
            return;
        }

        penalties[penaltyCount] = penalty;
        penaltyCount++;

        System.out.println("\nPenalty recorded successfully!");

    } catch (RecordNotFoundException
             | DuplicateRecordException
             | PrerequisiteMissingException
             | ValidationException e) {

        System.out.println("Unable to record penalty: " + e.getMessage());

    } catch (Exception e) {
        System.out.println("An unexpected error occurred: " + e.getMessage());
    }
}
private static void requestApproveRefund() {

    try {
        if (refundCount >= MAX_RECORDS) {
            System.out.println("Refund storage is full.");
            return;
        }

        System.out.println("\n========== REQUEST / APPROVE REFUND ==========");

        String refundId = readText("Enter refund ID: ");
        checkDuplicateRefundId(refundId);

        String assessmentId = readText("Enter assessment ID: ");
        TaxAssessment assessment = findAssessmentById(assessmentId);

        if (!"CONFIRMED".equals(assessment.getStatus())) {
            throw new PrerequisiteMissingException(
                    "Refunds require a confirmed assessment."
            );
        }

        RegisteredTaxpayer taxpayer = assessment.getDeclaration()
                .getObligation().getTaxpayer();

        checkPendingRefund(assessment);

        BigDecimal overpayment = calculateOverpayment(assessment);

        System.out.println("Verified overpayment: " + overpayment);

        if (overpayment.compareTo(BigDecimal.ZERO) <= 0) {
            throw new OverpaymentException(
                    "No verified overpayment exists for this assessment."
            );
        }

        BigDecimal requestedAmount = readMoney(
                "Enter requested refund amount: "
        );

        if (requestedAmount.compareTo(BigDecimal.ZERO) <= 0
                || requestedAmount.compareTo(overpayment) > 0) {

            throw new OverpaymentException(
                    "Refund must be positive and cannot exceed "
                    + overpayment
            );
        }

        LocalDate requestDate = LocalDate.now();

        TaxRefund refund = new TaxRefund(
                refundId,
                taxpayer,
                assessment,
                requestedAmount,
                requestDate,
                "PENDING"
        );

        refund.validate();

        System.out.println("\n========== REVIEW REFUND ==========");
        refund.printDetails();

        if (!readBoolean("Save this refund request?")) {
            System.out.println("Operation cancelled. Nothing was saved.");
            return;
        }

        refunds[refundCount] = refund;
        refundCount++;

        System.out.println("Refund request saved as PENDING.");

        if (readBoolean("Would you like to approve it now?")) {

            String staffNumber = readText(
                    "Enter approving officer staff number: "
            );

            RevenueOfficer officer =
                    findOfficerByStaffNumber(staffNumber);

            refund.approve(officer, overpayment);

            System.out.println("Refund approved successfully.");
            System.out.println("Status: " + refund.getStatus());

        } else {
            System.out.println("Refund remains PENDING.");
        }

    } catch (RecordNotFoundException
             | DuplicateRecordException
             | PrerequisiteMissingException
             | OverpaymentException
             | UnauthorizedApprovalException
             | ValidationException e) {

        System.out.println("Refund operation failed: " + e.getMessage());

    } catch (Exception e) {
        System.out.println("Unexpected error: " + e.getMessage());
    }
}
private static boolean isTaxpayerEligibleForClearance(
        RegisteredTaxpayer taxpayer) {

    if (!taxpayer.isActive()) {
        return false;
    }

    for (int i = 0; i < declarationCount; i++) {

        TaxDeclaration declaration = declarations[i];

        RegisteredTaxpayer owner = declaration.getObligation()
                .getTaxpayer();

        if (owner.getTin().equalsIgnoreCase(taxpayer.getTin())) {

            String status = declaration.getStatus();

            if ("SUBMITTED".equals(status) || "LATE".equals(status)) {
                boolean hasConfirmedAssessment = false;

                for (int j = 0; j < assessmentCount; j++) {
                    if (assessments[j].getDeclaration().getId()
                            .equalsIgnoreCase(declaration.getId())
                            && "CONFIRMED".equals(assessments[j].getStatus())) {

                        hasConfirmedAssessment = true;
                        break;
                    }
                }

                if (!hasConfirmedAssessment) {
                    return false;
                }
            }
        }
    }

    for (int i = 0; i < assessmentCount; i++) {

        TaxAssessment assessment = assessments[i];

        if (!"CONFIRMED".equals(assessment.getStatus())) {
            continue;
        }

        TaxObligation obligation = assessment.getDeclaration()
                .getObligation();

        if (!obligation.getTaxpayer().getTin()
                .equalsIgnoreCase(taxpayer.getTin())) {
            continue;
        }

        if (obligation.getDueDate().isBefore(LocalDate.now())) {

            BigDecimal balance =
                    calculateOutstandingBalance(assessment);

            if (balance.compareTo(BigDecimal.ZERO) > 0) {
                return false;
            }
        }
    }

    return true;
}
private static void requestIssueClearance() {

    try {
        if (clearanceCount >= MAX_RECORDS) {
            System.out.println("Clearance storage is full.");
            return;
        }

        System.out.println("\n========== TAX CLEARANCE ==========");

        String clearanceId = readText("Enter clearance ID: ");
        checkDuplicateClearanceId(clearanceId);

        String tin = readText("Enter taxpayer TIN: ");
        RegisteredTaxpayer taxpayer = findTaxpayerByTin(tin);

        LocalDate requestDate = LocalDate.now();

        LocalDate expiryDate = readDate(
                "Enter expiry date (YYYY-MM-DD): "
        );

        if (!expiryDate.isAfter(requestDate)) {
            throw new ValidationException(
                    "Expiry date must be after request date."
            );
        }

        boolean eligible =
                isTaxpayerEligibleForClearance(taxpayer);

        if (!eligible) {
            throw new PrerequisiteMissingException(
                    "Taxpayer is not eligible for tax clearance. "
                    + "Check active status, overdue balances and declarations."
            );
        }

        TaxClearance clearance = new TaxClearance(
                clearanceId,
                taxpayer,
                requestDate,
                expiryDate,
                "PENDING",
                null
        );

        clearance.validate();

        System.out.println("\n========== REVIEW CLEARANCE ==========");
        clearance.printDetails();

        if (!readBoolean("Save this clearance request?")) {
            System.out.println("Operation cancelled. Nothing was saved.");
            return;
        }

        if (!readBoolean("Issue this clearance now?")) {
            clearances[clearanceCount] = clearance;
            clearanceCount++;

            System.out.println("Clearance request saved as PENDING.");
            return;
        }

        String staffNumber = readText(
                "Enter approving officer staff number: "
        );

        RevenueOfficer officer =
                findOfficerByStaffNumber(staffNumber);

        eligible = isTaxpayerEligibleForClearance(taxpayer);

        clearance.issue(officer, eligible);

        clearances[clearanceCount] = clearance;
        clearanceCount++;

        System.out.println("Tax clearance issued successfully!");

    } catch (RecordNotFoundException
             | DuplicateRecordException
             | PrerequisiteMissingException
             | UnauthorizedApprovalException
             | ValidationException e) {

        System.out.println("Clearance failed: " + e.getMessage());

    } catch (Exception e) {
        System.out.println("Unexpected error: " + e.getMessage());
    }
}
private static boolean searchAndDisplay(
        Identifiable[] records,
        int count,
        String searchId) {

    boolean found = false;

    for (int i = 0; i < count; i++) {
        if (records[i] != null
                && records[i].getId().equalsIgnoreCase(searchId)) {

            displayRecord(records[i]);
            found = true;
        }
    }

    return found;
}
private static void searchRecord() {

    System.out.println("\n========== SEARCH RECORD ==========");
    System.out.println("1. Search by ID");
    System.out.println("2. Search taxpayer by TIN");

    String choice = readText("Choose search type: ");

    String searchValue = readText(
            choice.equals("2")
                    ? "Enter taxpayer TIN: "
                    : "Enter record ID: "
    );

    boolean found = false;

    if ("2".equals(choice)) {

        try {
            RegisteredTaxpayer taxpayer =
                    findTaxpayerByTin(searchValue);

            taxpayer.printDetails();
            found = true;

        } catch (RecordNotFoundException e) {
            System.out.println(e.getMessage());
        }

    } else if ("1".equals(choice)) {

        Identifiable[] individualRecords = individuals;
        Identifiable[] companyRecords = companies;
        Identifiable[] officerRecords = officers;
        Identifiable[] taxTypeRecords = taxTypes;
        Identifiable[] obligationRecords = obligations;
        Identifiable[] declarationRecords = declarations;
        Identifiable[] assessmentRecords = assessments;
        Identifiable[] paymentRecords = payments;
        Identifiable[] penaltyRecords = penalties;
        Identifiable[] refundRecords = refunds;
        Identifiable[] clearanceRecords = clearances;

        found |= searchAndDisplay(individualRecords,
                individualCount, searchValue);

        found |= searchAndDisplay(companyRecords,
                companyCount, searchValue);

        found |= searchAndDisplay(officerRecords,
                officerCount, searchValue);

        found |= searchAndDisplay(taxTypeRecords,
                taxTypeCount, searchValue);

        found |= searchAndDisplay(obligationRecords,
                obligationCount, searchValue);

        found |= searchAndDisplay(declarationRecords,
                declarationCount, searchValue);

        found |= searchAndDisplay(assessmentRecords,
                assessmentCount, searchValue);

        found |= searchAndDisplay(paymentRecords,
                paymentCount, searchValue);

        found |= searchAndDisplay(penaltyRecords,
                penaltyCount, searchValue);

        found |= searchAndDisplay(refundRecords,
                refundCount, searchValue);

        found |= searchAndDisplay(clearanceRecords,
                clearanceCount, searchValue);

    } else {
        System.out.println("Invalid search option.");
        return;
    }

    if (!found) {
        System.out.println("No matching record found.");
    }
}
private static void updateEligibleRecord() {

    try {
        System.out.println("\n========== UPDATE TAXPAYER ==========");

        String tin = readText("Enter taxpayer TIN: ");

        RegisteredTaxpayer taxpayer = findTaxpayerByTin(tin);

        System.out.println("\nCurrent taxpayer details:");
        taxpayer.printDetails();

        System.out.println("\nSelect field to update:");
        System.out.println("1. Email");
        System.out.println("2. Phone number");
        System.out.println("3. District");
        System.out.println("4. Sector");
        System.out.println("5. Tax office");
        System.out.println("0. Cancel");

        String choice = readText("Choose field: ");

        String newValue;

        String oldEmail = taxpayer.getEmail();
        String oldPhone = taxpayer.getPhoneNumber();
        String oldDistrict = taxpayer.getDistrict();
        String oldSector = taxpayer.getSector();
        String oldOffice = taxpayer.getTaxOffice();

        switch (choice) {

            case "1":
                newValue = readText("Enter new email: ");

                if (!readBoolean("Save new email?")) {
                    System.out.println("Update cancelled.");
                    return;
                }

                taxpayer.setEmail(newValue);
                break;

            case "2":
                newValue = readText("Enter new phone number: ");

                if (!readBoolean("Save new phone number?")) {
                    System.out.println("Update cancelled.");
                    return;
                }

                taxpayer.setPhoneNumber(newValue);
                break;

            case "3":
                newValue = readText("Enter new district: ");

                if (!readBoolean("Save new district?")) {
                    System.out.println("Update cancelled.");
                    return;
                }

                taxpayer.setDistrict(newValue);
                break;

            case "4":
                newValue = readText("Enter new sector: ");

                if (!readBoolean("Save new sector?")) {
                    System.out.println("Update cancelled.");
                    return;
                }

                taxpayer.setSector(newValue);
                break;

            case "5":
                newValue = readText("Enter new tax office: ");

                if (!readBoolean("Save new tax office?")) {
                    System.out.println("Update cancelled.");
                    return;
                }

                taxpayer.setTaxOffice(newValue);
                break;

            case "0":
                System.out.println("Update cancelled.");
                return;

            default:
                System.out.println("Invalid option.");
                return;
        }

        try {
            taxpayer.validate();
        } catch (ValidationException e) {
            taxpayer.setEmail(oldEmail);
            taxpayer.setPhoneNumber(oldPhone);
            taxpayer.setDistrict(oldDistrict);
            taxpayer.setSector(oldSector);
            taxpayer.setTaxOffice(oldOffice);
            throw e;
        }

        System.out.println("\nTaxpayer updated successfully!");
        taxpayer.printDetails();

    } catch (RecordNotFoundException | ValidationException e) {

        System.out.println("Update failed: " + e.getMessage());

    } catch (Exception e) {
        System.out.println("Unexpected error: " + e.getMessage());
    }
}
private static void viewTaxpayerStatement() {

    try {
        System.out.println("\n========== TAXPAYER STATEMENT ==========");

        String tin = readText("Enter taxpayer TIN: ");

        RegisteredTaxpayer taxpayer = findTaxpayerByTin(tin);

        System.out.println("\n======================================");
        System.out.println("         TAXPAYER STATEMENT");
        System.out.println("======================================");

        System.out.println("Name: " + taxpayer.getDisplayName());
        System.out.println("TIN: " + taxpayer.getTin());
        System.out.println("Status: " + taxpayer.getTaxpayerStatus());
        System.out.println("Date: " + LocalDate.now());

        BigDecimal totalAssessed = BigDecimal.ZERO;
        BigDecimal totalPaid = BigDecimal.ZERO;
        BigDecimal totalPenalties = BigDecimal.ZERO;
        BigDecimal totalOutstanding = BigDecimal.ZERO;

        System.out.println("\n--- OBLIGATIONS ---");

        for (int i = 0; i < obligationCount; i++) {

            TaxObligation obligation = obligations[i];

            if (obligation.getTaxpayer().getTin()
                    .equalsIgnoreCase(tin)) {

                System.out.println("Obligation: " + obligation.getId());
                System.out.println("Tax type: "
                        + obligation.getTaxType().getTaxName());
                System.out.println("Period: "
                        + obligation.getPeriodStart() + " to "
                        + obligation.getPeriodEnd());
                System.out.println("Due date: " + obligation.getDueDate());
            }
        }

        System.out.println("\n--- ASSESSMENTS ---");

        for (int i = 0; i < assessmentCount; i++) {

            TaxAssessment assessment = assessments[i];

            RegisteredTaxpayer owner = assessment.getDeclaration()
                    .getObligation().getTaxpayer();

            if (owner.getTin().equalsIgnoreCase(tin)) {

                System.out.println("\nAssessment ID: " + assessment.getId());
                System.out.println("Status: " + assessment.getStatus());
                System.out.println("Assessment total: "
                        + assessment.getAssessmentTotal());

                totalAssessed = totalAssessed.add(
                        assessment.getAssessmentTotal());

                BigDecimal paid =
                        calculateTotalPayments(assessment);

                BigDecimal penalty =
                        calculateTotalPenalties(assessment);

                totalPaid = totalPaid.add(paid);
                totalPenalties = totalPenalties.add(penalty);

                BigDecimal balance =
                        calculateOutstandingBalance(assessment);

                totalOutstanding = totalOutstanding.add(
                        balance.max(BigDecimal.ZERO));

                System.out.println("Payments: " + paid);
                System.out.println("Penalties: " + penalty);
                System.out.println("Outstanding: "
                        + balance.max(BigDecimal.ZERO));
            }
        }

        System.out.println("\n--- REFUNDS ---");

        for (int i = 0; i < refundCount; i++) {

            if (refunds[i].getTaxpayer().getTin()
                    .equalsIgnoreCase(tin)) {

                refunds[i].printDetails();
            }
        }

        System.out.println("\n======================================");
        System.out.println("         STATEMENT SUMMARY");
        System.out.println("======================================");

        System.out.println("Total assessed: " + totalAssessed);
        System.out.println("Total penalties: " + totalPenalties);
        System.out.println("Total payments: " + totalPaid);
        System.out.println("Outstanding balance: " + totalOutstanding);

    } catch (RecordNotFoundException e) {

        System.out.println("Error: " + e.getMessage());

    } catch (Exception e) {
        System.out.println("Unexpected error: " + e.getMessage());
    }
}
private static void viewOutstandingBalances() {

    System.out.println("\n========== OUTSTANDING BALANCES ==========");

    BigDecimal grandTotal = BigDecimal.ZERO;
    int found = 0;

    for (int i = 0; i < assessmentCount; i++) {

        TaxAssessment assessment = assessments[i];

        if (!"CONFIRMED".equals(assessment.getStatus())) {
            continue;
        }

        BigDecimal balance =
                calculateOutstandingBalance(assessment);

        if (balance.compareTo(BigDecimal.ZERO) > 0) {

            found++;

            RegisteredTaxpayer taxpayer =
                    assessment.getDeclaration()
                            .getObligation().getTaxpayer();

            System.out.println("\nAssessment ID: " + assessment.getId());
            System.out.println("Taxpayer: " + taxpayer.getDisplayName());
            System.out.println("TIN: " + taxpayer.getTin());
            System.out.println("Balance: " + balance);

            grandTotal = grandTotal.add(balance);
        }
    }

    if (found == 0) {
        System.out.println("No outstanding balances found.");
    }

    System.out.println("\nNumber of unpaid assessments: " + found);
    System.out.println("Total outstanding: " + grandTotal);
}
private static void viewTaxReports() {

    System.out.println("\n========== TAX REPORTS ==========");
    System.out.println("1. Registration Report");
    System.out.println("2. Declaration Report");
    System.out.println("3. Assessment Report");
    System.out.println("4. Payment and Penalty Report");
    System.out.println("5. Overall System Summary");

    String choice = readText("Choose report: ");

    switch (choice) {

        case "1":
            registrationReport();
            break;

        case "2":
            declarationReport();
            break;

        case "3":
            assessmentReport();
            break;

        case "4":
            paymentPenaltyReport();
            break;

        case "5":
            overallSystemReport();
            break;

        default:
            System.out.println("Invalid report option.");
    }
}
private static void registrationReport() {

    System.out.println("\n========== REGISTRATION REPORT ==========");

    System.out.println("Individual taxpayers: " + individualCount);
    System.out.println("Corporate taxpayers: " + companyCount);
    System.out.println("Revenue officers: " + officerCount);
    System.out.println("Tax types: " + taxTypeCount);

    System.out.println("Total taxpayers: "
            + (individualCount + companyCount));
}
private static void declarationReport() {

    int submitted = 0;
    int late = 0;
    int rejected = 0;

    for (int i = 0; i < declarationCount; i++) {

        String status = declarations[i].getStatus();

        if ("SUBMITTED".equals(status)) {
            submitted++;
        } else if ("LATE".equals(status)) {
            late++;
        } else if ("REJECTED".equals(status)) {
            rejected++;
        }
    }

    System.out.println("\n========== DECLARATION REPORT ==========");

    System.out.println("Total declarations: " + declarationCount);
    System.out.println("Submitted: " + submitted);
    System.out.println("Late: " + late);
    System.out.println("Rejected: " + rejected);
}
private static void assessmentReport() {

    int draft = 0;
    int confirmed = 0;
    int cancelled = 0;

    BigDecimal totalAssessed = BigDecimal.ZERO;

    for (int i = 0; i < assessmentCount; i++) {

        TaxAssessment assessment = assessments[i];

        if ("DRAFT".equals(assessment.getStatus())) {
            draft++;
        } else if ("CONFIRMED".equals(assessment.getStatus())) {
            confirmed++;
            totalAssessed = totalAssessed.add(
                    assessment.getAssessmentTotal());
        } else if ("CANCELLED".equals(assessment.getStatus())) {
            cancelled++;
        }
    }

    System.out.println("\n========== ASSESSMENT REPORT ==========");

    System.out.println("Total assessments: " + assessmentCount);
    System.out.println("Draft: " + draft);
    System.out.println("Confirmed: " + confirmed);
    System.out.println("Cancelled: " + cancelled);
    System.out.println("Total confirmed assessed tax: " + totalAssessed);
}
private static void paymentPenaltyReport() {

    BigDecimal totalPayments = BigDecimal.ZERO;
    BigDecimal totalPenalties = BigDecimal.ZERO;

    for (int i = 0; i < paymentCount; i++) {
        totalPayments = totalPayments.add(payments[i].getAmount());
    }

    for (int i = 0; i < penaltyCount; i++) {
        totalPenalties = totalPenalties.add(
                penalties[i].getPenaltyAmount());
    }

    System.out.println("\n========== PAYMENT / PENALTY REPORT ==========");

    System.out.println("Number of payments: " + paymentCount);
    System.out.println("Total payments: " + totalPayments);

    System.out.println("Number of penalties: " + penaltyCount);
    System.out.println("Total penalties: " + totalPenalties);
}

private static void overallSystemReport() {

    System.out.println("\n========== OVERALL SYSTEM REPORT ==========");

    System.out.println("Individual taxpayers: " + individualCount);
    System.out.println("Corporate taxpayers: " + companyCount);
    System.out.println("Revenue officers: " + officerCount);
    System.out.println("Tax types: " + taxTypeCount);
    System.out.println("Obligations: " + obligationCount);
    System.out.println("Declarations: " + declarationCount);
    System.out.println("Assessments: " + assessmentCount);
    System.out.println("Payments: " + paymentCount);
    System.out.println("Penalties: " + penaltyCount);
    System.out.println("Refunds: " + refundCount);
    System.out.println("Clearances: " + clearanceCount);

    System.out.println("\nTotal outstanding balances:");

    BigDecimal totalOutstanding = BigDecimal.ZERO;

    for (int i = 0; i < assessmentCount; i++) {

        if ("CONFIRMED".equals(assessments[i].getStatus())) {

            totalOutstanding = totalOutstanding.add(
                    calculateOutstandingBalance(assessments[i])
                            .max(BigDecimal.ZERO));
        }
    }

    System.out.println(totalOutstanding);
}
private static void demonstratePolymorphism() {

    System.out.println("\n========== POLYMORPHISM DEMONSTRATION ==========");

    int totalRecords =
            individualCount
            + companyCount
            + officerCount
            + taxTypeCount;

    if (totalRecords == 0) {
        System.out.println("Register some records first.");
        return;
    }

    Identifiable[] records = new Identifiable[totalRecords];

    int index = 0;

    for (int i = 0; i < individualCount; i++) {
        records[index++] = individuals[i];
    }

    for (int i = 0; i < companyCount; i++) {
        records[index++] = companies[i];
    }

    for (int i = 0; i < officerCount; i++) {
        records[index++] = officers[i];
    }

    for (int i = 0; i < taxTypeCount; i++) {
        records[index++] = taxTypes[i];
    }

    for (int i = 0; i < records.length; i++) {

        System.out.println("\nObject " + (i + 1));

        System.out.println("ID: " + records[i].getId());

        System.out.println(
                "Display name: " + records[i].getDisplayName()
        );

        System.out.println(
                "Active: " + records[i].isActive()
        );

        System.out.println(
                "Actual class: "
                + records[i].getClass().getSimpleName()
        );
    }

    System.out.println("\nPolymorphism demonstrated successfully!");
}

}
