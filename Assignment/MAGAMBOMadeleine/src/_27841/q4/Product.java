package _27841.q4;

import java.util.Date;

public class Product extends Supplier {
    private final String productName;
    private final double unitPrice;
    private final int quantity;

    public Product(int id, Date createdDate, Date updatedDate,
                   String orgName, String address, String contactEmail,
                   String deptName, String deptCode, String departmentHead,
                   String supplierName, String supplierTIN, String contact,
                   String productName, double unitPrice, int quantity) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail,
                deptName, deptCode, departmentHead,
                supplierName, supplierTIN, contact);
        this.productName = requireText(productName, "productName");
        this.unitPrice = requirePositive(unitPrice, "unitPrice");
        if (quantity < 0) {
            throw new IllegalArgumentException("quantity cannot be negative");
        }
        this.quantity = quantity;
    }

    public String getProductName() {
        return productName;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return super.toString() + ", Product{" +
                "productName='" + productName + '\'' +
                ", unitPrice=" + unitPrice +
                ", quantity=" + quantity +
                '}';
    }
}

