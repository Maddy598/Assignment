package _27841.q4;

import java.util.Date;

public class Inspection extends Delivery {
    private final String inspectorName;
    private final String status;
    private final String remarks;

    public Inspection(int id, Date createdDate, Date updatedDate,
                      String orgName, String address, String contactEmail,
                      String deptName, String deptCode, String departmentHead,
                      String supplierName, String supplierTIN, String contact,
                      String productName, double unitPrice, int quantity,
                      String poNumber, Date orderDate, double totalAmount,
                      Date deliveryDate, String deliveredBy,
                      String inspectorName, String status, String remarks) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail,
                deptName, deptCode, departmentHead,
                supplierName, supplierTIN, contact,
                productName, unitPrice, quantity,
                poNumber, orderDate, totalAmount,
                deliveryDate, deliveredBy);
        this.inspectorName = requireText(inspectorName, "inspectorName");
        if (status == null || !(status.equalsIgnoreCase("Passed") || status.equalsIgnoreCase("Failed"))) {
            throw new IllegalArgumentException("status must be 'Passed' or 'Failed'");
        }
        this.status = status;
        this.remarks = requireText(remarks, "remarks");
    }

    public String getInspectorName() {
        return inspectorName;
    }

    public String getStatus() {
        return status;
    }

    public String getRemarks() {
        return remarks;
    }

    @Override
    public String toString() {
        return super.toString() + ", Inspection{" +
                "inspectorName='" + inspectorName + '\'' +
                ", status='" + status + '\'' +
                ", remarks='" + remarks + '\'' +
                '}';
    }
}

