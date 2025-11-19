package _27841.q3;

import java.util.Date;

public class Employee extends Employer {
    private final String employeeName;
    private final double salary;
    private final String employeeTIN;

    public Employee(int id, Date createdDate, Date updatedDate,
                    String authorityName, String region, String email,
                    String categoryName, double rate, String code,
                    String tin, String taxpayerName, String address,
                    String employerName, String employerTIN, String contact,
                    String employeeName, double salary, String employeeTIN) {
        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code,
                tin, taxpayerName, address,
                employerName, employerTIN, contact);
        this.employeeName = requireText(employeeName, "employeeName");
        this.salary = requirePositive(salary, "salary");
        this.employeeTIN = requirePattern(employeeTIN, "employeeTIN", "\\d{9}", "employeeTIN must be 9 digits");
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public double getSalary() {
        return salary;
    }

    public String getEmployeeTIN() {
        return employeeTIN;
    }

    @Override
    public String toString() {
        return super.toString() + ", Employee{" +
                "employeeName='" + employeeName + '\'' +
                ", salary=" + salary +
                ", employeeTIN='" + employeeTIN + '\'' +
                '}';
    }
}

