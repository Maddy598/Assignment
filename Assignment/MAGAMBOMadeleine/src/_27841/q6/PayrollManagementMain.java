package _27841.q6;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class PayrollManagementMain {
    private static final String STUDENT_ID = "27841";
    
    private static void printWithId(String message) {
        System.out.println(STUDENT_ID + " - " + message);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

        try {
            printWithId("=== PAYROLL MANAGEMENT SYSTEM (RSSB) ===");
            printWithId("Enter Entity details:");
            printWithId("ID: ");
            int id = Integer.parseInt(scanner.nextLine());
            printWithId("Created Date (yyyy-MM-dd): ");
            Date createdDate = dateFormat.parse(scanner.nextLine());
            printWithId("Updated Date (yyyy-MM-dd): ");
            Date updatedDate = dateFormat.parse(scanner.nextLine());

            printWithId("\nEnter Organization details:");
            printWithId("Organization Name: ");
            String orgName = scanner.nextLine();
            printWithId("Organization Code (min 3 chars): ");
            String orgCode = scanner.nextLine();
            printWithId("RSSB Number (8 digits): ");
            String rssbNumber = scanner.nextLine();
            printWithId("Contact Email: ");
            String contactEmail = scanner.nextLine();

            printWithId("\nEnter Department details:");
            printWithId("Department Name: ");
            String deptName = scanner.nextLine();
            printWithId("Department Code (min 3 chars): ");
            String deptCode = scanner.nextLine();
            printWithId("Manager Name: ");
            String managerName = scanner.nextLine();

            printWithId("\nEnter Employee details:");
            printWithId("Employee ID (>= 1000): ");
            String employeeID = scanner.nextLine();
            printWithId("Full Name: ");
            String fullName = scanner.nextLine();
            printWithId("Position: ");
            String position = scanner.nextLine();
            printWithId("Base Salary: ");
            double baseSalary = Double.parseDouble(scanner.nextLine());
            printWithId("RSSB Registered (true/false): ");
            boolean rssbRegistered = Boolean.parseBoolean(scanner.nextLine());

            printWithId("\nEnter Payroll Period details:");
            printWithId("Month (1-12): ");
            int month = Integer.parseInt(scanner.nextLine());
            printWithId("Year (>= 2000): ");
            int year = Integer.parseInt(scanner.nextLine());
            printWithId("Start Date (yyyy-MM-dd): ");
            Date startDate = dateFormat.parse(scanner.nextLine());
            printWithId("End Date (yyyy-MM-dd): ");
            Date endDate = dateFormat.parse(scanner.nextLine());

            printWithId("\nEnter Salary Structure details:");
            printWithId("Basic Pay: ");
            double basicPay = Double.parseDouble(scanner.nextLine());
            printWithId("Transport Allowance: ");
            double transportAllowance = Double.parseDouble(scanner.nextLine());
            printWithId("Housing Allowance: ");
            double housingAllowance = Double.parseDouble(scanner.nextLine());

            printWithId("\nEnter Deduction details:");
            printWithId("PAYE Tax: ");
            double payeTax = Double.parseDouble(scanner.nextLine());
            printWithId("Loan Deduction: ");
            double loanDeduction = Double.parseDouble(scanner.nextLine());
            double rssbContribution = basicPay * 0.05; // 5% of basicPay
            printWithId("RSSB Contribution (auto-calculated as 5% of basicPay): " + rssbContribution);

            printWithId("\nEnter Allowance details:");
            printWithId("Overtime Hours: ");
            double overtimeHours = Double.parseDouble(scanner.nextLine());
            printWithId("Overtime Rate: ");
            double overtimeRate = Double.parseDouble(scanner.nextLine());
            printWithId("Bonus: ");
            double bonus = Double.parseDouble(scanner.nextLine());

            // Calculate gross salary and deductions
            double overtimeAmount = overtimeHours * overtimeRate;
            double grossSalary = basicPay + transportAllowance + housingAllowance + overtimeAmount + bonus;
            double totalDeductions = rssbContribution + payeTax + loanDeduction;
            double netSalary = grossSalary - totalDeductions;

            printWithId("\nEnter Payslip details:");
            printWithId("Payslip Number: ");
            String payslipNumber = scanner.nextLine();
            printWithId("Issue Date (yyyy-MM-dd): ");
            Date issueDate = dateFormat.parse(scanner.nextLine());

            Payslip payslip = new Payslip(
                    id, createdDate, updatedDate,
                    orgName, orgCode, rssbNumber, contactEmail,
                    deptName, deptCode, managerName,
                    employeeID, fullName, position, baseSalary, rssbRegistered,
                    month, year, startDate, endDate,
                    basicPay, transportAllowance, housingAllowance,
                    rssbContribution, payeTax, loanDeduction,
                    overtimeHours, overtimeRate, bonus,
                    grossSalary, totalDeductions, netSalary,
                    payslipNumber, issueDate
            );

            printWithId("\n=== ALL INSERTED DATA ===");
            printWithId(payslip.toString());

            printWithId("\n=== GENERATED PAYSLIP ===");
            payslip.generatePayslip();

        } catch (Exception e) {
            printWithId("Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}

