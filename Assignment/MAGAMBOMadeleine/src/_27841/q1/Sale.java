package _27841.q1;

import java.util.Date;

public class Sale extends Purchase {
    private final Date saleDate;
    private final int soldQuantity;
    private final String customerName;

    public Sale(int id, Date createdDate, Date updatedDate,
                String warehouseName, String location, String contactNumber,
                String categoryName, String categoryCode,
                String supplierName, String supplierEmail, String supplierPhone,
                String productName, double unitPrice, int stockLimit,
                int quantityAvailable, int reorderLevel,
                Date purchaseDate, int purchasedQuantity, String purchaseSupplierName,
                Date saleDate, int soldQuantity, String customerName) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit, quantityAvailable, reorderLevel,
                purchaseDate, purchasedQuantity, purchaseSupplierName);
        this.saleDate = requireDate(saleDate, "saleDate");
        if (soldQuantity <= 0) {
            throw new IllegalArgumentException("soldQuantity must be greater than 0");
        }
        this.soldQuantity = soldQuantity;
        this.customerName = requireText(customerName, "customerName");
    }

    public Date getSaleDate() {
        return new Date(saleDate.getTime());
    }

    public int getSoldQuantity() {
        return soldQuantity;
    }

    public String getCustomerName() {
        return customerName;
    }

    @Override
    public String toString() {
        return super.toString() + ", Sale{" +
                "saleDate=" + formatDate(saleDate) +
                ", soldQuantity=" + soldQuantity +
                ", customerName='" + customerName + '\'' +
                '}';
    }
}

