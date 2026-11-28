# Tax Administration Management System

A console application written in Java that manages taxpayers, revenue officers, tax types and the full tax lifecycle: obligations, declarations, assessments, payments, penalties, refunds and tax clearances. Records are held in memory (arrays) for the duration of a run.

## Requirements

- JDK 8 or later

## Build and run

From the project root:

```
javac -d bin $(find src -name "*.java")
java -cp bin com.auca.main.Main
```

On Windows PowerShell:

```
javac -d bin (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp bin com.auca.main.Main
```

## Suggested order of use

1. Register a taxpayer (option 1 or 2), a revenue officer (3) and a tax type (4)
2. Create a tax obligation (5)
3. File a declaration (6), assess it (7) and confirm the assessment (8)
4. Record penalties (13) and payments (12)
5. Request or approve a refund (14) and request or issue a tax clearance (15)
6. Use options 9 to 11 and 16 to 21 for viewing, searching, updating and reporting

## Business rules

- TIN has 9 digits, national ID has 16 digits, dates use `YYYY-MM-DD`
- A declaration filed after the obligation due date is marked `LATE`
- Declared tax must equal taxable amount multiplied by the tax rate
- Payments are accepted only for `CONFIRMED` assessments; a payment above the outstanding balance is recorded as an overpayment that can be refunded
- Penalties are `LATE_FILING` (on the declared tax of a late declaration) or `LATE_PAYMENT` (on the unpaid tax of an overdue obligation)
- A refund cannot exceed the verified overpayment or the approving officer's approval limit
- A clearance requires an active taxpayer with no unassessed declarations and no overdue unpaid balances

## Main features

| Menu | Feature |
|---:|---|
| 1 | Register Individual Taxpayer |
| 2 | Register Corporate Taxpayer |
| 3 | Register Revenue Officer |
| 4 | Register Tax Type |
| 5 | Create Tax Obligation |
| 6 | File Tax Declaration |
| 7 | Assess Declaration |
| 8 | Confirm Assessment |
| 9 | View All Records |
| 10 | View Declaration History |
| 11 | View Assessment History |
| 12 | Record Tax Payment |
| 13 | Calculate / Record Penalty |
| 14 | Request / Approve Refund |
| 15 | Request / Issue Tax Clearance |
| 16 | Search Record by ID / TIN |
| 17 | Update Eligible Record |
| 18 | View Taxpayer Statement |
| 19 | View Outstanding Balances |
| 20 | View Tax Reports |
| 21 | Demonstrate Polymorphism |
| 0 | Exit |

## Structure

```
src/com/auca/
  abstracts/            TaxParty, RegisteredTaxpayer
  interfaces/           Identifiable, Validatable
  exceptions/           custom checked exceptions
  individualtaxpayer/   corporatetaxpayer/   revenueofficer/
  taxtype/   taxobligation/   taxdeclaration/   taxassessment/
  taxpayment/   penalty/   taxrefund/   taxclearance/
  main/                 Main (menu and workflows)
```
