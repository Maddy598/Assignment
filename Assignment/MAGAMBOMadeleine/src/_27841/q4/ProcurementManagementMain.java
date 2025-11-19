package _27841.q4;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class ProcurementManagementMain {
    private static final String STUDENT_ID = "27841";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setLenient(false);

        try {
            System.out.println("Enter Organization and Department Details");
            int id = readInt(scanner, "Entity ID (>0): ");
            Date createdDate = readDate(scanner, sdf, "Created Date (yyyy-MM-dd): ");
            Date updatedDate = readDate(scanner, sdf, "Updated Date (yyyy-MM-dd): ");
            String orgName = readText(scanner, "Organization Name: ");
            String orgAddress = readText(scanner, "Organization Address: ");
            String contactEmail = readText(scanner, "Organization Email: ");
            String deptName = readText(scanner, "Department Name: ");
            String deptCode = readText(scanner, "Department Code (>=3 alphanumeric): ");
            String departmentHead = readText(scanner, "Department Head: ");

            System.out.println("\nEnter Supplier and Product Details");
            String supplierName = readText(scanner, "Supplier Name: ");
            String supplierTIN = readText(scanner, "Supplier TIN (9 digits): ");
            String supplierContact = readText(scanner, "Supplier Contact (10 digits): ");
            String productName = readText(scanner, "Product Name: ");
            double unitPrice = readDouble(scanner, "Unit Price (>0): ");
            int quantity = readInt(scanner, "Quantity (>=0): ");

            System.out.println("\nEnter Purchase Order, Delivery, and Inspection Details");
            String poNumber = readText(scanner, "PO Number: ");
            Date orderDate = readDate(scanner, sdf, "Order Date (yyyy-MM-dd): ");
            double totalAmount = readDouble(scanner, "PO Total Amount (>0): ");
            Date deliveryDate = readDate(scanner, sdf, "Delivery Date (yyyy-MM-dd): ");
            String deliveredBy = readText(scanner, "Delivered By: ");
            String inspectorName = readText(scanner, "Inspector Name: ");
            String inspectionStatus = readText(scanner, "Inspection Status (Passed/Failed): ");
            String inspectionRemarks = readText(scanner, "Inspection Remarks: ");

            System.out.println("\nEnter Invoice Details");
            String invoiceNo = readText(scanner, "Invoice Number: ");
            double invoiceAmount = readDouble(scanner, "Invoice Amount (>0): ");

            System.out.println("\nEnter Additional Invoices to Sum (enter 0 to stop)");
            List<Invoice> invoiceList = new ArrayList<>();
            boolean addMore = true;
            while (addMore) {
                String addChoice = readText(scanner, "Add another invoice? (yes/no): ");
                if (!addChoice.equalsIgnoreCase("yes")) {
                    addMore = false;
                    break;
                }
                String addInvoiceNo = readText(scanner, "Invoice Number: ");
                double addInvoiceAmount = readDouble(scanner, "Invoice Amount (>0): ");
                Invoice extraInvoice = new Invoice(
                        id, createdDate, updatedDate,
                        orgName, orgAddress, contactEmail,
                        deptName, deptCode, departmentHead,
                        supplierName, supplierTIN, supplierContact,
                        productName, unitPrice, quantity,
                        poNumber, orderDate, totalAmount,
                        deliveryDate, deliveredBy,
                        inspectorName, inspectionStatus, inspectionRemarks,
                        addInvoiceNo, addInvoiceAmount
                );
                invoiceList.add(extraInvoice);
            }

            Invoice mainInvoice = new Invoice(
                    id, createdDate, updatedDate,
                    orgName, orgAddress, contactEmail,
                    deptName, deptCode, departmentHead,
                    supplierName, supplierTIN, supplierContact,
                    productName, unitPrice, quantity,
                    poNumber, orderDate, totalAmount,
                    deliveryDate, deliveredBy,
                    inspectorName, inspectionStatus, inspectionRemarks,
                    invoiceNo, invoiceAmount
            );
            invoiceList.add(mainInvoice);

            Date reportDate = readDate(scanner, sdf, "Report Date (yyyy-MM-dd): ");
            String reportSummary = readText(scanner, "Report Summary: ");

            ProcurementReport report = new ProcurementReport(
                    id, createdDate, updatedDate,
                    orgName, orgAddress, contactEmail,
                    deptName, deptCode, departmentHead,
                    supplierName, supplierTIN, supplierContact,
                    productName, unitPrice, quantity,
                    poNumber, orderDate, totalAmount,
                    deliveryDate, deliveredBy,
                    inspectorName, inspectionStatus, inspectionRemarks,
                    invoiceNo, invoiceAmount,
                    reportDate, reportSummary
            );

            double totalInvoices = report.calculateTotal(invoiceList);

            printWithId(mainInvoice.toString());
            printWithId(report.toString());
            printWithId("Total Invoice Amount: " + String.format("%.2f", totalInvoices));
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

