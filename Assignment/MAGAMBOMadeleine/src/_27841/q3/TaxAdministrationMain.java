package _27841.q3;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class TaxAdministrationMain {
    private static final String STUDENT_ID = "27841";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setLenient(false);

        try {
            System.out.println("Enter Authority and Category Details");
            int id = readInt(scanner, "Entity ID (>0): ");
            Date createdDate = readDate(scanner, sdf, "Created Date (yyyy-MM-dd): ");
            Date updatedDate = readDate(scanner, sdf, "Updated Date (yyyy-MM-dd): ");
            String authorityName = readText(scanner, "Authority Name: ");
            String region = readText(scanner, "Authority Region: ");
            String email = readText(scanner, "Authority Email: ");
            String categoryName = readText(scanner, "Tax Category Name: ");
            double rate = readDouble(scanner, "Tax Rate (>0), e.g., 0.15: ");
            String code = readText(scanner, "Tax Category Code (>=3 alphanumeric): ");

            System.out.println("\nEnter Taxpayer and Employer Details");
            String taxpayerTin = readText(scanner, "Taxpayer TIN (9 digits): ");
            String taxpayerName = readText(scanner, "Taxpayer Name: ");
            String taxpayerAddress = readText(scanner, "Taxpayer Address: ");
            String employerName = readText(scanner, "Employer Name: ");
            String employerTin = readText(scanner, "Employer TIN (9 digits): ");
            String employerContact = readText(scanner, "Employer Contact (10 digits): ");

            System.out.println("\nEnter Employee Details");
            String employeeName = readText(scanner, "Employee Name: ");
            double salary = readDouble(scanner, "Employee Salary (>0): ");
            String employeeTin = readText(scanner, "Employee TIN (9 digits): ");

            Employee employee = new Employee(
                    id, createdDate, updatedDate,
                    authorityName, region, email,
                    categoryName, rate, code,
                    taxpayerTin, taxpayerName, taxpayerAddress,
                    employerName, employerTin, employerContact,
                    employeeName, salary, employeeTin
            );

            System.out.println("\nEnter Declaration, Assessment, and Payment Details");
            String declarationMonth = readText(scanner, "Declaration Month (e.g., 2025-10): ");
            double totalIncome = readDouble(scanner, "Total Income (>=0): ");
            Date assessmentDate = readDate(scanner, sdf, "Assessment Date (yyyy-MM-dd): ");
            double assessedTax = readDouble(scanner, "Assessed Tax (>=0): ");
            Date paymentDate = readDate(scanner, sdf, "Payment Date (yyyy-MM-dd): ");
            double paymentAmount = readDouble(scanner, "Payment Amount (>0): ");

            System.out.println("\nEnter Tax Record Details");
            String receiptNo = readText(scanner, "Receipt Number: ");
            double totalTax = readDouble(scanner, "Recorded Total Tax (>=0): ");
            double credits = readDouble(scanner, "Tax Credits (>=0, default 100 if negative): ");

            TaxRecord taxRecord = new TaxRecord(
                    employee.getId(),
                    employee.getCreatedDate(),
                    employee.getUpdatedDate(),
                    employee.getAuthorityName(),
                    employee.getRegion(),
                    employee.getEmail(),
                    employee.getCategoryName(),
                    employee.getRate(),
                    employee.getCode(),
                    employee.getTin(),
                    employee.getTaxpayerName(),
                    employee.getAddress(),
                    employee.getEmployerName(),
                    employee.getEmployerTIN(),
                    employee.getContact(),
                    employee.getEmployeeName(),
                    employee.getSalary(),
                    employee.getEmployeeTIN(),
                    declarationMonth,
                    totalIncome,
                    assessmentDate,
                    assessedTax,
                    paymentDate,
                    paymentAmount,
                    receiptNo,
                    totalTax,
                    credits
            );

            printWithId(employee.toString());
            printWithId(taxRecord.toString());
            printWithId("Computed Payable Tax: " + String.format("%.2f", taxRecord.computeTax()));
        } catch (ParseException | TaxDataException ex) {
            printWithId("Error: " + ex.getMessage());
        } finally {
            scanner.close();
        }
    }

    private static void printWithId(String message) {
        System.out.println(STUDENT_ID + " " + message);
    }

    private static String readText(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int readInt(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return Integer.parseInt(scanner.nextLine().trim());
    }

    private static double readDouble(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return Double.parseDouble(scanner.nextLine().trim());
    }

    private static Date readDate(Scanner scanner, SimpleDateFormat sdf, String prompt) throws ParseException {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        return sdf.parse(input);
    }
}

