package _27841.q6;

import java.util.Date;
import java.util.regex.Pattern;

public class Organization extends Entity {
    private String orgName;
    private String orgCode;
    private String rssbNumber;
    private String contactEmail;

    public Organization(int id, Date createdDate, Date updatedDate,
                       String orgName, String orgCode, String rssbNumber, String contactEmail) {
        super(id, createdDate, updatedDate);
        if (orgCode == null || orgCode.length() < 3) {
            throw new IllegalArgumentException("Organization code must be at least 3 characters");
        }
        if (rssbNumber == null || !rssbNumber.matches("\\d{8}")) {
            throw new IllegalArgumentException("RSSB number must be exactly 8 digits");
        }
        if (contactEmail == null || !isValidEmail(contactEmail)) {
            throw new IllegalArgumentException("Invalid email format");
        }
        this.orgName = orgName;
        this.orgCode = orgCode;
        this.rssbNumber = rssbNumber;
        this.contactEmail = contactEmail;
    }

    private boolean isValidEmail(String email) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
        return Pattern.matches(emailRegex, email);
    }

    public String getOrgName() {
        return orgName;
    }

    public String getOrgCode() {
        return orgCode;
    }

    public String getRssbNumber() {
        return rssbNumber;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    @Override
    public String toString() {
        return super.toString() + "\nOrganization{" +
                "orgName='" + orgName + '\'' +
                ", orgCode='" + orgCode + '\'' +
                ", rssbNumber='" + rssbNumber + '\'' +
                ", contactEmail='" + contactEmail + '\'' +
                '}';
    }
}

