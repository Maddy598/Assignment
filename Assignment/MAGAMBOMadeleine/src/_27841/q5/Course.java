package _27841.q5;

import java.util.Date;

public class Course extends Department {
    private final String courseName;
    private final String courseCode;
    private final int credits;

    public Course(int id, Date createdDate, Date updatedDate,
                  String institutionName, String code, String address,
                  String departmentName, String departmentHead,
                  String courseName, String courseCode, int credits) {
        super(id, createdDate, updatedDate, institutionName, code, address,
                departmentName, departmentHead);
        this.courseName = requireText(courseName, "courseName");
        this.courseCode = requireText(courseCode, "courseCode");
        if (credits <= 0) {
            throw new IllegalArgumentException("credits must be greater than 0");
        }
        this.credits = credits;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public int getCredits() {
        return credits;
    }

    @Override
    public String toString() {
        return super.toString() + ", Course{" +
                "courseName='" + courseName + '\'' +
                ", courseCode='" + courseCode + '\'' +
                ", credits=" + credits +
                '}';
    }
}

