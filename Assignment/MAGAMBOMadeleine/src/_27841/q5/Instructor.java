package _27841.q5;

import java.util.Date;

public class Instructor extends Course {
    private final String instructorName;
    private final String email;
    private final String phone;

    public Instructor(int id, Date createdDate, Date updatedDate,
                      String institutionName, String code, String address,
                      String departmentName, String departmentHead,
                      String courseName, String courseCode, int credits,
                      String instructorName, String email, String phone) {
        super(id, createdDate, updatedDate, institutionName, code, address,
                departmentName, departmentHead,
                courseName, courseCode, credits);
        this.instructorName = requireText(instructorName, "instructorName");
        this.email = requirePattern(email, "email",
                "^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$",
                "email must be valid");
        this.phone = requirePattern(phone, "phone", "\\d{10}",
                "phone must be a 10-digit number");
    }

    public String getInstructorName() {
        return instructorName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    @Override
    public String toString() {
        return super.toString() + ", Instructor{" +
                "instructorName='" + instructorName + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                '}';
    }
}

