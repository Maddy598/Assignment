package _27841.q6;

import java.util.Date;

public class Deduction extends SalaryStructure {
    private double rssbContribution;
    private double payeTax;
    private double loanDeduction;

    public Deduction(int id, Date createdDate, Date updatedDate,
                   String orgName, String orgCode, String rssbNumber, String contactEmail,
                   String deptName, String deptCode, String managerName,
                   String employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                   int month, int year, Date startDate, Date endDate,
                   double basicPay, double transportAllowance, double housingAllowance,
                   double rssbContribution, double payeTax, double loanDeduction) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail,
              deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered,
              month, year, startDate, endDate, basicPay, transportAllowance, housingAllowance);
        if (rssbContribution < 0 || payeTax < 0 || loanDeduction < 0) {
            throw new IllegalArgumentException("All deductions must be >= 0");
        }
        // RSSB contribution should be 5% of basicPay
        double expectedRssb = basicPay * 0.05;
        if (Math.abs(rssbContribution - expectedRssb) > 0.01) {
            throw new IllegalArgumentException("RSSB contribution must be 5% of basicPay");
        }
        this.rssbContribution = rssbContribution;
        this.payeTax = payeTax;
        this.loanDeduction = loanDeduction;
    }

    public double getRssbContribution() {
        return rssbContribution;
    }

    public double getPayeTax() {
        return payeTax;
    }

    public double getLoanDeduction() {
        return loanDeduction;
    }

    @Override
    public String toString() {
        return super.toString() + "\nDeduction{" +
                "rssbContribution=" + rssbContribution +
                ", payeTax=" + payeTax +
                ", loanDeduction=" + loanDeduction +
                '}';
    }
}

