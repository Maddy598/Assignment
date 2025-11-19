package _27841.q6;

import java.util.Date;

public final class Payslip extends Payroll {
    private String payslipNumber;
    private Date issueDate;

    public Payslip(int id, Date createdDate, Date updatedDate,
                  String orgName, String orgCode, String rssbNumber, String contactEmail,
                  String deptName, String deptCode, String managerName,
                  String employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                  int month, int year, Date startDate, Date endDate,
                  double basicPay, double transportAllowance, double housingAllowance,
                  double rssbContribution, double payeTax, double loanDeduction,
                  double overtimeHours, double overtimeRate, double bonus,
                  double grossSalary, double totalDeductions, double netSalary,
                  String payslipNumber, Date issueDate) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail,
              deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered,
              month, year, startDate, endDate, basicPay, transportAllowance, housingAllowance,
              rssbContribution, payeTax, loanDeduction, overtimeHours, overtimeRate, bonus,
              grossSalary, totalDeductions, netSalary);
        this.payslipNumber = payslipNumber;
        this.issueDate = issueDate;
    }

    public String getPayslipNumber() {
        return payslipNumber;
    }

    public Date getIssueDate() {
        return issueDate;
    }

    public void generatePayslip() {
        System.out.println("==========================================");
        System.out.println("           PAYSLIP - " + payslipNumber);
        System.out.println("==========================================");
        System.out.println("Employee ID: " + getEmployeeID());
        System.out.println("Name: " + getFullName());
        System.out.println("Position: " + getPosition());
        System.out.println("Organization: " + getOrgName());
        System.out.println("Department: " + getDeptName());
        System.out.println("Pay Period: " + getMonth() + "/" + getYear());
        System.out.println("Issue Date: " + issueDate);
        System.out.println("------------------------------------------");
        System.out.println("EARNINGS:");
        System.out.println("  Basic Pay: " + String.format("%.2f", getBasicPay()));
        System.out.println("  Transport Allowance: " + String.format("%.2f", getTransportAllowance()));
        System.out.println("  Housing Allowance: " + String.format("%.2f", getHousingAllowance()));
        System.out.println("  Overtime (" + getOvertimeHours() + " hrs @ " + getOvertimeRate() + "): " + 
                          String.format("%.2f", getOvertimeHours() * getOvertimeRate()));
        System.out.println("  Bonus: " + String.format("%.2f", getBonus()));
        System.out.println("  GROSS SALARY: " + String.format("%.2f", getGrossSalary()));
        System.out.println("------------------------------------------");
        System.out.println("DEDUCTIONS:");
        System.out.println("  RSSB Contribution (5%): " + String.format("%.2f", getRssbContribution()));
        System.out.println("  PAYE Tax: " + String.format("%.2f", getPayeTax()));
        System.out.println("  Loan Deduction: " + String.format("%.2f", getLoanDeduction()));
        System.out.println("  TOTAL DEDUCTIONS: " + String.format("%.2f", getTotalDeductions()));
        System.out.println("------------------------------------------");
        System.out.println("NET SALARY: " + String.format("%.2f", getNetSalary()));
        System.out.println("==========================================");
    }

    @Override
    public String toString() {
        return super.toString() + "\nPayslip{" +
                "payslipNumber='" + payslipNumber + '\'' +
                ", issueDate=" + issueDate +
                '}';
    }
}

