package _27841.q1;

import java.util.Date;

public final class StockReport extends Inventory {
    private final Date reportDate;
    private final String remarks;

    public StockReport(int id, Date createdDate, Date updatedDate,
                       String warehouseName, String location, String contactNumber,
                       String categoryName, String categoryCode,
                       String supplierName, String supplierEmail, String supplierPhone,
                       String productName, double unitPrice, int stockLimit,
                       int quantityAvailable, int reorderLevel,
                       Date purchaseDate, int purchasedQuantity, String purchaseSupplierName,
                       Date saleDate, int soldQuantity, String customerName,
                       int totalItems, double stockValue,
                       Date reportDate, String remarks) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit, quantityAvailable, reorderLevel,
                purchaseDate, purchasedQuantity, purchaseSupplierName,
                saleDate, soldQuantity, customerName,
                totalItems, stockValue);
        this.reportDate = requireDate(reportDate, "reportDate");
        this.remarks = requireText(remarks, "remarks");
    }

    public Date getReportDate() {
        return new Date(reportDate.getTime());
    }

    public String getRemarks() {
        return remarks;
    }

    public String generateReport() {
        double averageStockValue = getTotalItems() == 0 ? 0 : getStockValue() / getTotalItems();
        String summary = "Report Date: " + formatDate(reportDate) +
                ", Total Items: " + getTotalItems() +
                ", Stock Value: " + getStockValue() +
                ", Sold Quantity: " + getSoldQuantity() +
                ", Average Item Value: " + String.format("%.2f", averageStockValue) +
                ", Remarks: " + remarks;
        return summary;
    }

    @Override
    public String toString() {
        return super.toString() + ", StockReport{" +
                "reportDate=" + formatDate(reportDate) +
                ", remarks='" + remarks + '\'' +
                '}';
    }
}

