package _27841.q5;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class AttendanceManagementMain {
    private static final String STUDENT_ID = "27841";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setLenient(false);

        try {
            System.out.println("Enter Institution and Department Details");
            int id = readInt(scanner, "Entity ID (>0): ");
            Date createdDate = readDate(scanner, sdf, "Created Date (yyyy-MM-dd): ");
            Date updatedDate = readDate(scanner, sdf, "Updated Date (yyyy-MM-dd): ");
            String institutionName = readText(scanner, "Institution Name: ");
            String code = readText(scanner, "Institution Code (>=3 characters): ");
            String address = readText(scanner, "Institution Address: ");
            String departmentName = readText(scanner, "Department Name: ");
            String departmentHead = readText(scanner, "Department Head: ");

            System.out.println("\nEnter Course and Instructor Details");
            String courseName = readText(scanner, "Course Name: ");
            String courseCode = readText(scanner, "Course Code: ");
            int credits = readInt(scanner, "Course Credits (>0): ");
            String instructorName = readText(scanner, "Instructor Name: ");
            String instructorEmail = readText(scanner, "Instructor Email: ");
            String instructorPhone = readText(scanner, "Instructor Phone (10 digits): ");

            System.out.println("\nEnter Student and Session Details");
            String studentName = readText(scanner, "Student Name: ");
            String studentId = readText(scanner, "Student ID: ");
            int studentAge = readInt(scanner, "Student Age (>0): ");
            Date sessionDate = readDate(scanner, sdf, "Session Date (yyyy-MM-dd): ");
            String topic = readText(scanner, "Session Topic: ");

            System.out.println("\nEnter Attendance Record Details");
            String recordStudentId = readText(scanner, "Attendance Record Student ID: ");
            String sessionId = readText(scanner, "Attendance Session ID: ");
            String status = readText(scanner, "Attendance Status (Present/Absent): ");

            System.out.println("\nEnter Leave Request Details");
            Date requestDate = readDate(scanner, sdf, "Leave Request Date (yyyy-MM-dd): ");
            String reason = readText(scanner, "Leave Reason: ");
            boolean approved = readText(scanner, "Leave Approved? (true/false): ").equalsIgnoreCase("true");

            System.out.println("\nEnter Summary Details");
            Date reportDate = readDate(scanner, sdf, "Report Date (yyyy-MM-dd): ");
            int totalPresent = readInt(scanner, "Total Present (>=0): ");
            int totalAbsent = readInt(scanner, "Total Absent (>=0): ");
            int totalSessions = readInt(scanner, "Total Sessions (>0): ");

            AttendanceSummary summary = new AttendanceSummary(
                    id, createdDate, updatedDate,
                    institutionName, code, address,
                    departmentName, departmentHead,
                    courseName, courseCode, credits,
                    instructorName, instructorEmail, instructorPhone,
                    studentName, studentId, studentAge,
                    sessionDate, topic,
                    recordStudentId, sessionId, status,
                    requestDate, reason, approved,
                    reportDate, totalPresent, totalAbsent, totalSessions
            );

            printWithId(summary.toString());
            printWithId("Attendance Percentage: " + String.format("%.2f", summary.generateSummary()) + "%");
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

    private static Date readDate(Scanner scanner, SimpleDateFormat sdf, String prompt) throws ParseException {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        return sdf.parse(input);
    }
}

