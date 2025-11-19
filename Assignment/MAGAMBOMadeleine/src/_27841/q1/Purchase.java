package _27841.q1;

import java.util.Date;

public class Purchase extends StockItem {
    private final Date purchaseDate;
    private final int purchasedQuantity;
    private final String purchaseSupplierName;

    public Purchase(int id, Date createdDate, Date updatedDate,
                    String warehouseName, String location, String contactNumber,
                    String categoryName, String categoryCode,
                    String supplierName, String supplierEmail, String supplierPhone,
                    String productName, double unitPrice, int stockLimit,
                    int quantityAvailable, int reorderLevel,
                    Date purchaseDate, int purchasedQuantity, String purchaseSupplierName) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit, quantityAvailable, reorderLevel);
        this.purchaseDate = requireDate(purchaseDate, "purchaseDate");
        if (purchasedQuantity <= 0) {
            throw new IllegalArgumentException("purchasedQuantity must be greater than 0");
        }
        this.purchasedQuantity = purchasedQuantity;
        this.purchaseSupplierName = requireText(purchaseSupplierName, "purchaseSupplierName");
    }

    public Date getPurchaseDate() {
        return new Date(purchaseDate.getTime());
    }

    public int getPurchasedQuantity() {
        return purchasedQuantity;
    }

    public String getPurchaseSupplierName() {
        return purchaseSupplierName;
    }

    @Override
    public String toString() {
        return super.toString() + ", Purchase{" +
                "purchaseDate=" + formatDate(purchaseDate) +
                ", purchasedQuantity=" + purchasedQuantity +
                ", purchaseSupplierName='" + purchaseSupplierName + '\'' +
                '}';
    }
}

