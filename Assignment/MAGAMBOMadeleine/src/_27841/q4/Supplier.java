package _27841.q4;

import java.util.Date;

public class Supplier extends Department {
    private final String supplierName;
    private final String supplierTIN;
    private final String contact;

    public Supplier(int id, Date createdDate, Date updatedDate,
                    String orgName, String address, String contactEmail,
                    String deptName, String deptCode, String departmentHead,
                    String supplierName, String supplierTIN, String contact) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail,
                deptName, deptCode, departmentHead);
        this.supplierName = requireText(supplierName, "supplierName");
        this.supplierTIN = requirePattern(supplierTIN, "supplierTIN", "\\d{9}",
                "supplierTIN must be 9 digits");
        this.contact = requirePattern(contact, "contact", "\\d{10}",
                "contact must be a 10-digit phone number");
    }

    public String getSupplierName() {
        return supplierName;
    }

    public String getSupplierTIN() {
        return supplierTIN;
    }

    public String getContact() {
        return contact;
    }

    @Override
    public String toString() {
        return super.toString() + ", Supplier{" +
                "supplierName='" + supplierName + '\'' +
                ", supplierTIN='" + supplierTIN + '\'' +
                ", contact='" + contact + '\'' +
                '}';
    }
}

