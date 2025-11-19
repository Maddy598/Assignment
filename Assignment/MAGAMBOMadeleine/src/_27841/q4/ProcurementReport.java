package _27841.q4;

import java.util.Date;
import java.util.List;

public final class ProcurementReport extends Invoice {
    private final Date reportDate;
    private final String summary;

    public ProcurementReport(int id, Date createdDate, Date updatedDate,
                             String orgName, String address, String contactEmail,
                             String deptName, String deptCode, String departmentHead,
                             String supplierName, String supplierTIN, String contact,
                             String productName, double unitPrice, int quantity,
                             String poNumber, Date orderDate, double totalAmount,
                             Date deliveryDate, String deliveredBy,
                             String inspectorName, String status, String remarks,
                             String invoiceNo, double invoiceAmount,
                             Date reportDate, String summary) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail,
                deptName, deptCode, departmentHead,
                supplierName, supplierTIN, contact,
                productName, unitPrice, quantity,
                poNumber, orderDate, totalAmount,
                deliveryDate, deliveredBy,
                inspectorName, status, remarks,
                invoiceNo, invoiceAmount);
        this.reportDate = requireDate(reportDate, "reportDate");
        this.summary = requireText(summary, "summary");
    }

    public Date getReportDate() {
        return new Date(reportDate.getTime());
    }

    public String getSummary() {
        return summary;
    }

    public double calculateTotal(List<Invoice> invoices) {
        if (invoices == null || invoices.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (Invoice invoice : invoices) {
            if (invoice != null) {
                sum += invoice.getInvoiceAmount();
            }
        }
        return sum;
    }

    @Override
    public String toString() {
        return super.toString() + ", ProcurementReport{" +
                "reportDate=" + formatDate(reportDate) +
                ", summary='" + summary + '\'' +
                '}';
    }
}

