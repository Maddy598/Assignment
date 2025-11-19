package _27841.q5;

import java.util.Date;

public class AttendanceRecord extends ClassSession {
    private final String recordStudentId;
    private final String sessionId;
    private final String status;

    public AttendanceRecord(int id, Date createdDate, Date updatedDate,
                            String institutionName, String code, String address,
                            String departmentName, String departmentHead,
                            String courseName, String courseCode, int credits,
                            String instructorName, String email, String phone,
                            String studentName, String studentID, int age,
                            Date sessionDate, String topic,
                            String recordStudentId, String sessionId, String status) {
        super(id, createdDate, updatedDate, institutionName, code, address,
                departmentName, departmentHead,
                courseName, courseCode, credits,
                instructorName, email, phone,
                studentName, studentID, age,
                sessionDate, topic);
        this.recordStudentId = requireText(recordStudentId, "recordStudentId");
        this.sessionId = requireText(sessionId, "sessionId");
        if (status == null || !(status.equalsIgnoreCase("Present") || status.equalsIgnoreCase("Absent"))) {
            throw new IllegalArgumentException("status must be 'Present' or 'Absent'");
        }
        this.status = status;
    }

    public String getRecordStudentId() {
        return recordStudentId;
    }

    public String getSessionId() {
        return sessionId;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return super.toString() + ", AttendanceRecord{" +
                "recordStudentId='" + recordStudentId + '\'' +
                ", sessionId='" + sessionId + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}

