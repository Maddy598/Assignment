package _27841.q4;

import java.util.Date;

public class PurchaseOrder extends Product {
    private final String poNumber;
    private final Date orderDate;
    private final double totalAmount;

    public PurchaseOrder(int id, Date createdDate, Date updatedDate,
                         String orgName, String address, String contactEmail,
                         String deptName, String deptCode, String departmentHead,
                         String supplierName, String supplierTIN, String contact,
                         String productName, double unitPrice, int quantity,
                         String poNumber, Date orderDate, double totalAmount) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail,
                deptName, deptCode, departmentHead,
                supplierName, supplierTIN, contact,
                productName, unitPrice, quantity);
        this.poNumber = requireText(poNumber, "poNumber");
        this.orderDate = requireDate(orderDate, "orderDate");
        this.totalAmount = requirePositive(totalAmount, "totalAmount");
    }

    public String getPoNumber() {
        return poNumber;
    }

    public Date getOrderDate() {
        return new Date(orderDate.getTime());
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    @Override
    public String toString() {
        return super.toString() + ", PurchaseOrder{" +
                "poNumber='" + poNumber + '\'' +
                ", orderDate=" + formatDate(orderDate) +
                ", totalAmount=" + totalAmount +
                '}';
    }
}

