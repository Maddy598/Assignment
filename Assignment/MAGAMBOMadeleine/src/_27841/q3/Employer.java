package _27841.q3;

import java.util.Date;

public class Employer extends Taxpayer {
    private final String employerName;
    private final String employerTIN;
    private final String contact;

    public Employer(int id, Date createdDate, Date updatedDate,
                    String authorityName, String region, String email,
                    String categoryName, double rate, String code,
                    String tin, String taxpayerName, String address,
                    String employerName, String employerTIN, String contact) {
        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code,
                tin, taxpayerName, address);
        this.employerName = requireText(employerName, "employerName");
        this.employerTIN = requirePattern(employerTIN, "employerTIN", "\\d{9}", "employerTIN must be 9 digits");
        this.contact = requirePattern(contact, "contact", "\\d{10}", "contact must be a 10-digit phone number");
    }

    public String getEmployerName() {
        return employerName;
    }

    public String getEmployerTIN() {
        return employerTIN;
    }

    public String getContact() {
        return contact;
    }

    @Override
    public String toString() {
        return super.toString() + ", Employer{" +
                "employerName='" + employerName + '\'' +
                ", employerTIN='" + employerTIN + '\'' +
                ", contact='" + contact + '\'' +
                '}';
    }
}

