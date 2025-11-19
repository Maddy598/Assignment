package _27841.q5;

import java.util.Date;

public class ClassSession extends Student {
    private final Date sessionDate;
    private final String topic;

    public ClassSession(int id, Date createdDate, Date updatedDate,
                        String institutionName, String code, String address,
                        String departmentName, String departmentHead,
                        String courseName, String courseCode, int credits,
                        String instructorName, String email, String phone,
                        String studentName, String studentID, int age,
                        Date sessionDate, String topic) {
        super(id, createdDate, updatedDate, institutionName, code, address,
                departmentName, departmentHead,
                courseName, courseCode, credits,
                instructorName, email, phone,
                studentName, studentID, age);
        this.sessionDate = requireDate(sessionDate, "sessionDate");
        this.topic = requireText(topic, "topic");
    }

    public Date getSessionDate() {
        return new Date(sessionDate.getTime());
    }

    public String getTopic() {
        return topic;
    }

    @Override
    public String toString() {
        return super.toString() + ", ClassSession{" +
                "sessionDate=" + formatDate(sessionDate) +
                ", topic='" + topic + '\'' +
                '}';
    }
}

