package _27841.q5;

import java.util.Date;

public class Student extends Instructor {
    private final String studentName;
    private final String studentID;
    private final int age;

    public Student(int id, Date createdDate, Date updatedDate,
                   String institutionName, String code, String address,
                   String departmentName, String departmentHead,
                   String courseName, String courseCode, int credits,
                   String instructorName, String email, String phone,
                   String studentName, String studentID, int age) {
        super(id, createdDate, updatedDate, institutionName, code, address,
                departmentName, departmentHead,
                courseName, courseCode, credits,
                instructorName, email, phone);
        this.studentName = requireText(studentName, "studentName");
        this.studentID = requireText(studentID, "studentID");
        if (age <= 0) {
            throw new IllegalArgumentException("age must be greater than 0");
        }
        this.age = age;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getStudentID() {
        return studentID;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return super.toString() + ", Student{" +
                "studentName='" + studentName + '\'' +
                ", studentID='" + studentID + '\'' +
                ", age=" + age +
                '}';
    }
}

