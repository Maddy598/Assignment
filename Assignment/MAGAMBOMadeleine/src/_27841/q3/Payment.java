package _27841.q3;

import java.util.Date;

public class Payment extends TaxAssessment {
    private final Date paymentDate;
    private final double paymentAmount;

    public Payment(int id, Date createdDate, Date updatedDate,
                   String authorityName, String region, String email,
                   String categoryName, double rate, String code,
                   String tin, String taxpayerName, String address,
                   String employerName, String employerTIN, String contact,
                   String employeeName, double salary, String employeeTIN,
                   String declarationMonth, double totalIncome,
                   Date assessmentDate, double assessedTax,
                   Date paymentDate, double paymentAmount) {
        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code,
                tin, taxpayerName, address,
                employerName, employerTIN, contact,
                employeeName, salary, employeeTIN,
                declarationMonth, totalIncome,
                assessmentDate, assessedTax);
        this.paymentDate = requireDate(paymentDate, "paymentDate");
        this.paymentAmount = requirePositive(paymentAmount, "paymentAmount");
    }

    public Date getPaymentDate() {
        return new Date(paymentDate.getTime());
    }

    public double getPaymentAmount() {
        return paymentAmount;
    }

    @Override
    public String toString() {
        return super.toString() + ", Payment{" +
                "paymentDate=" + formatDate(paymentDate) +
                ", paymentAmount=" + paymentAmount +
                '}';
    }
}

