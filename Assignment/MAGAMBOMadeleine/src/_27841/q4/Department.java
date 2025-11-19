package _27841.q4;

import java.util.Date;

public class Department extends Organization {
    private final String deptName;
    private final String deptCode;
    private final String departmentHead;

    public Department(int id, Date createdDate, Date updatedDate,
                      String orgName, String address, String contactEmail,
                      String deptName, String deptCode, String departmentHead) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail);
        this.deptName = requireText(deptName, "deptName");
        this.deptCode = requirePattern(deptCode, "deptCode",
                "[A-Za-z0-9]{3,}",
                "deptCode must be alphanumeric with at least 3 characters");
        this.departmentHead = requireText(departmentHead, "departmentHead");
    }

    public String getDeptName() {
        return deptName;
    }

    public String getDeptCode() {
        return deptCode;
    }

    public String getDepartmentHead() {
        return departmentHead;
    }

    @Override
    public String toString() {
        return super.toString() + ", Department{" +
                "deptName='" + deptName + '\'' +
                ", deptCode='" + deptCode + '\'' +
                ", departmentHead='" + departmentHead + '\'' +
                '}';
    }
}

