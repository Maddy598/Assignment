package _27841.q1;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class StockManagementMain {
    private static final String STUDENT_ID = "27841";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setLenient(false);

        try {
            System.out.println("Enter Product Details");
            int id = readInt(scanner, "Entity ID: ");
            Date createdDate = readDate(scanner, sdf, "Created Date (yyyy-MM-dd): ");
            Date updatedDate = readDate(scanner, sdf, "Updated Date (yyyy-MM-dd): ");
            String warehouseName = readText(scanner, "Warehouse Name: ");
            String location = readText(scanner, "Warehouse Location: ");
            String contactNumber = readText(scanner, "Warehouse Contact (10 digits): ");
            String categoryName = readText(scanner, "Category Name: ");
            String categoryCode = readText(scanner, "Category Code (>=3 alphanumeric): ");
            String supplierName = readText(scanner, "Supplier Name: ");
            String supplierEmail = readText(scanner, "Supplier Email: ");
            String supplierPhone = readText(scanner, "Supplier Phone (10 digits): ");
            String productName = readText(scanner, "Product Name: ");
            double unitPrice = readDouble(scanner, "Unit Price (>0): ");
            int stockLimit = readInt(scanner, "Stock Limit (>=0): ");

            Product product = new Product(
                    id, createdDate, updatedDate,
                    warehouseName, location, contactNumber,
                    categoryName, categoryCode,
                    supplierName, supplierEmail, supplierPhone,
                    productName, unitPrice, stockLimit
            );

            System.out.println("\nEnter Sale Details");
            int quantityAvailable = readInt(scanner, "Quantity Available (>=0): ");
            int reorderLevel = readInt(scanner, "Reorder Level (>=0): ");
            Date purchaseDate = readDate(scanner, sdf, "Purchase Date (yyyy-MM-dd): ");
            int purchasedQuantity = readInt(scanner, "Purchased Quantity (>0): ");
            String purchaseSupplierName = readText(scanner, "Purchase Supplier Name: ");
            Date saleDate = readDate(scanner, sdf, "Sale Date (yyyy-MM-dd): ");
            int soldQuantity = readInt(scanner, "Sold Quantity (>0): ");
            String customerName = readText(scanner, "Customer Name: ");
            int totalItems = readInt(scanner, "Inventory Total Items (>=0): ");
            double stockValue = readDouble(scanner, "Inventory Stock Value (>=0): ");
            Date reportDate = readDate(scanner, sdf, "Report Date (yyyy-MM-dd): ");
            String remarks = readText(scanner, "Report Remarks: ");

            Sale sale = new Sale(
                    id, createdDate, updatedDate,
                    warehouseName, location, contactNumber,
                    categoryName, categoryCode,
                    supplierName, supplierEmail, supplierPhone,
                    productName, unitPrice, stockLimit,
                    quantityAvailable, reorderLevel,
                    purchaseDate, purchasedQuantity, purchaseSupplierName,
                    saleDate, soldQuantity, customerName
            );

            StockReport report = new StockReport(
                    id, createdDate, updatedDate,
                    warehouseName, location, contactNumber,
                    categoryName, categoryCode,
                    supplierName, supplierEmail, supplierPhone,
                    productName, unitPrice, stockLimit,
                    quantityAvailable, reorderLevel,
                    purchaseDate, purchasedQuantity, purchaseSupplierName,
                    saleDate, soldQuantity, customerName,
                    totalItems, stockValue,
                    reportDate, remarks
            );

            printWithId(product.toString());
            printWithId(sale.toString());
            printWithId("Stock Report Summary -> " + report.generateReport());
        } catch (ParseException | IllegalArgumentException ex) {
            printWithId("Error: " + ex.getMessage());
        } finally {
            scanner.close();
        }
    }

    private static void printWithId(String message) {
        System.out.println(STUDENT_ID + " " + message);
    }

    private static String readText(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int readInt(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return Integer.parseInt(scanner.nextLine().trim());
    }

    private static double readDouble(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return Double.parseDouble(scanner.nextLine().trim());
    }

    private static Date readDate(Scanner scanner, SimpleDateFormat sdf, String prompt) throws ParseException {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        return sdf.parse(input);
    }
}

