package _27841.q5;

import java.util.Date;

public final class AttendanceSummary extends LeaveRequest {
    private final Date reportDate;
    private final int totalPresent;
    private final int totalAbsent;
    private final int totalSessions;

    public AttendanceSummary(int id, Date createdDate, Date updatedDate,
                             String institutionName, String code, String address,
                             String departmentName, String departmentHead,
                             String courseName, String courseCode, int credits,
                             String instructorName, String email, String phone,
                             String studentName, String studentID, int age,
                             Date sessionDate, String topic,
                             String recordStudentId, String sessionId, String status,
                             Date requestDate, String reason, boolean approved,
                             Date reportDate, int totalPresent, int totalAbsent, int totalSessions) {
        super(id, createdDate, updatedDate, institutionName, code, address,
                departmentName, departmentHead,
                courseName, courseCode, credits,
                instructorName, email, phone,
                studentName, studentID, age,
                sessionDate, topic,
                recordStudentId, sessionId, status,
                requestDate, reason, approved);
        this.reportDate = requireDate(reportDate, "reportDate");
        this.totalPresent = (int) requireNonNegative(totalPresent, "totalPresent");
        this.totalAbsent = (int) requireNonNegative(totalAbsent, "totalAbsent");
        this.totalSessions = (int) requirePositive(totalSessions, "totalSessions");
    }

    public Date getReportDate() {
        return new Date(reportDate.getTime());
    }

    public int getTotalPresent() {
        return totalPresent;
    }

    public int getTotalAbsent() {
        return totalAbsent;
    }

    public int getTotalSessions() {
        return totalSessions;
    }

    public double generateSummary() {
        return (totalPresent / (double) totalSessions) * 100.0;
    }

    @Override
    public String toString() {
        return super.toString() + ", AttendanceSummary{" +
                "reportDate=" + formatDate(reportDate) +
                ", totalPresent=" + totalPresent +
                ", totalAbsent=" + totalAbsent +
                ", totalSessions=" + totalSessions +
                ", attendancePercentage=" + String.format("%.2f", generateSummary()) + "%" +
                '}';
    }
}

