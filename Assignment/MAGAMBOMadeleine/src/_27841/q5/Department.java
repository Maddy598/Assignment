package _27841.q5;

import java.util.Date;

public class Department extends Institution {
    private final String departmentName;
    private final String departmentHead;

    public Department(int id, Date createdDate, Date updatedDate,
                      String institutionName, String code, String address,
                      String departmentName, String departmentHead) {
        super(id, createdDate, updatedDate, institutionName, code, address);
        this.departmentName = requireText(departmentName, "departmentName");
        this.departmentHead = requireText(departmentHead, "departmentHead");
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public String getDepartmentHead() {
        return departmentHead;
    }

    @Override
    public String toString() {
        return super.toString() + ", Department{" +
                "departmentName='" + departmentName + '\'' +
                ", departmentHead='" + departmentHead + '\'' +
                '}';
    }
}

