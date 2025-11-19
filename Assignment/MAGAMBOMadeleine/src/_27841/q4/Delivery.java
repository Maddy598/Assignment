package _27841.q4;

import java.util.Date;

public class Delivery extends PurchaseOrder {
    private final Date deliveryDate;
    private final String deliveredBy;

    public Delivery(int id, Date createdDate, Date updatedDate,
                    String orgName, String address, String contactEmail,
                    String deptName, String deptCode, String departmentHead,
                    String supplierName, String supplierTIN, String contact,
                    String productName, double unitPrice, int quantity,
                    String poNumber, Date orderDate, double totalAmount,
                    Date deliveryDate, String deliveredBy) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail,
                deptName, deptCode, departmentHead,
                supplierName, supplierTIN, contact,
                productName, unitPrice, quantity,
                poNumber, orderDate, totalAmount);
        this.deliveryDate = requireDate(deliveryDate, "deliveryDate");
        this.deliveredBy = requireText(deliveredBy, "deliveredBy");
    }

    public Date getDeliveryDate() {
        return new Date(deliveryDate.getTime());
    }

    public String getDeliveredBy() {
        return deliveredBy;
    }

    @Override
    public String toString() {
        return super.toString() + ", Delivery{" +
                "deliveryDate=" + formatDate(deliveryDate) +
                ", deliveredBy='" + deliveredBy + '\'' +
                '}';
    }
}

