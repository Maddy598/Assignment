package _27841.q6;

import java.util.Date;

public class Payroll extends Allowance {
    private double grossSalary;
    private double totalDeductions;
    private double netSalary;

    public Payroll(int id, Date createdDate, Date updatedDate,
                  String orgName, String orgCode, String rssbNumber, String contactEmail,
                  String deptName, String deptCode, String managerName,
                  String employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                  int month, int year, Date startDate, Date endDate,
                  double basicPay, double transportAllowance, double housingAllowance,
                  double rssbContribution, double payeTax, double loanDeduction,
                  double overtimeHours, double overtimeRate, double bonus,
                  double grossSalary, double totalDeductions, double netSalary) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail,
              deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered,
              month, year, startDate, endDate, basicPay, transportAllowance, housingAllowance,
              rssbContribution, payeTax, loanDeduction, overtimeHours, overtimeRate, bonus);
        
        // Calculate expected values
        double expectedGross = basicPay + transportAllowance + housingAllowance + (overtimeHours * overtimeRate) + bonus;
        double expectedDeductions = rssbContribution + payeTax + loanDeduction;
        double expectedNet = expectedGross - expectedDeductions;
        
        if (Math.abs(grossSalary - expectedGross) > 0.01) {
            throw new IllegalArgumentException("Gross salary must equal basic + allowances");
        }
        if (Math.abs(totalDeductions - expectedDeductions) > 0.01) {
            throw new IllegalArgumentException("Total deductions must equal sum of all deductions");
        }
        if (Math.abs(netSalary - expectedNet) > 0.01) {
            throw new IllegalArgumentException("Net salary must equal gross - deductions");
        }
        
        this.grossSalary = grossSalary;
        this.totalDeductions = totalDeductions;
        this.netSalary = netSalary;
    }

    public double getGrossSalary() {
        return grossSalary;
    }

    public double getTotalDeductions() {
        return totalDeductions;
    }

    public double getNetSalary() {
        return netSalary;
    }

    @Override
    public String toString() {
        return super.toString() + "\nPayroll{" +
                "grossSalary=" + grossSalary +
                ", totalDeductions=" + totalDeductions +
                ", netSalary=" + netSalary +
                '}';
    }
}

