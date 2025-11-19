package _27841.q1;

import java.util.Date;

public class Supplier extends Category {
    private final String supplierName;
    private final String supplierEmail;
    private final String supplierPhone;

    public Supplier(int id, Date createdDate, Date updatedDate,
                    String warehouseName, String location, String contactNumber,
                    String categoryName, String categoryCode,
                    String supplierName, String supplierEmail, String supplierPhone) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode);
        this.supplierName = requireText(supplierName, "supplierName");
        if (supplierEmail == null || !supplierEmail.matches("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$")) {
            throw new IllegalArgumentException("supplierEmail must be a valid email");
        }
        this.supplierEmail = supplierEmail;
        if (supplierPhone == null || !supplierPhone.matches("\\d{10}")) {
            throw new IllegalArgumentException("supplierPhone must be a 10-digit number");
        }
        this.supplierPhone = supplierPhone;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public String getSupplierEmail() {
        return supplierEmail;
    }

    public String getSupplierPhone() {
        return supplierPhone;
    }

    @Override
    public String toString() {
        return super.toString() + ", Supplier{" +
                "supplierName='" + supplierName + '\'' +
                ", supplierEmail='" + supplierEmail + '\'' +
                ", supplierPhone='" + supplierPhone + '\'' +
                '}';
    }
}

