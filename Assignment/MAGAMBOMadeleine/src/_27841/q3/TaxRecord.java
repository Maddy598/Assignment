package _27841.q3;

import java.util.Date;

public final class TaxRecord extends Payment {
    private static final double DEFAULT_RATE = 0.15;
    private static final double DEFAULT_CREDITS = 100.0;

    private final String receiptNo;
    private final double totalTax;
    private final double credits;

    public TaxRecord(int id, Date createdDate, Date updatedDate,
                     String authorityName, String region, String email,
                     String categoryName, double rate, String code,
                     String tin, String taxpayerName, String address,
                     String employerName, String employerTIN, String contact,
                     String employeeName, double salary, String employeeTIN,
                     String declarationMonth, double totalIncome,
                     Date assessmentDate, double assessedTax,
                     Date paymentDate, double paymentAmount,
                     String receiptNo, double totalTax, double credits) {
        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code,
                tin, taxpayerName, address,
                employerName, employerTIN, contact,
                employeeName, salary, employeeTIN,
                declarationMonth, totalIncome,
                assessmentDate, assessedTax,
                paymentDate, paymentAmount);
        this.receiptNo = requireText(receiptNo, "receiptNo");
        this.totalTax = requireNonNegative(totalTax, "totalTax");
        this.credits = credits < 0 ? DEFAULT_CREDITS : credits;
    }

    public String getReceiptNo() {
        return receiptNo;
    }

    public double getTotalTax() {
        return totalTax;
    }

    public double getCredits() {
        return credits;
    }

    public double computeTax() {
        double effectiveRate = getRate() > 0 ? getRate() : DEFAULT_RATE;
        double computed = (getSalary() * effectiveRate) - credits;
        return Math.max(computed, 0);
    }

    @Override
    public String toString() {
        return super.toString() + ", TaxRecord{" +
                "receiptNo='" + receiptNo + '\'' +
                ", totalTax=" + totalTax +
                ", credits=" + credits +
                ", computedTax=" + String.format("%.2f", computeTax()) +
                '}';
    }
}

