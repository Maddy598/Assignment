package _27841.q6;

import java.util.Date;

public class Employee extends Department {
    private String employeeID;
    private String fullName;
    private String position;
    private double baseSalary;
    private boolean rssbRegistered;

    public Employee(int id, Date createdDate, Date updatedDate,
                   String orgName, String orgCode, String rssbNumber, String contactEmail,
                   String deptName, String deptCode, String managerName,
                   String employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail,
              deptName, deptCode, managerName);
        if (employeeID == null || employeeID.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee ID must not be empty");
        }
        try {
            int empId = Integer.parseInt(employeeID);
            if (empId < 1000) {
                throw new IllegalArgumentException("Employee ID must be at least 1000");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Employee ID must be a valid number >= 1000");
        }
        if (baseSalary <= 0) {
            throw new IllegalArgumentException("Base salary must be greater than 0");
        }
        this.employeeID = employeeID;
        this.fullName = fullName;
        this.position = position;
        this.baseSalary = baseSalary;
        this.rssbRegistered = rssbRegistered;
    }

    public String getEmployeeID() {
        return employeeID;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPosition() {
        return position;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public boolean isRssbRegistered() {
        return rssbRegistered;
    }

    @Override
    public String toString() {
        return super.toString() + "\nEmployee{" +
                "employeeID='" + employeeID + '\'' +
                ", fullName='" + fullName + '\'' +
                ", position='" + position + '\'' +
                ", baseSalary=" + baseSalary +
                ", rssbRegistered=" + rssbRegistered +
                '}';
    }
}

