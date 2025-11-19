package _27841.q5;

import java.util.Date;

public class Institution extends Entity {
    private final String institutionName;
    private final String code;
    private final String address;

    public Institution(int id, Date createdDate, Date updatedDate,
                       String institutionName, String code, String address) {
        super(id, createdDate, updatedDate);
        this.institutionName = requireText(institutionName, "institutionName");
        this.code = requirePattern(code, "code", "[A-Za-z0-9]{3,}",
                "code must be at least 3 characters");
        this.address = requireText(address, "address");
    }

    public String getInstitutionName() {
        return institutionName;
    }

    public String getCode() {
        return code;
    }

    public String getAddress() {
        return address;
    }

    @Override
    public String toString() {
        return super.toString() + ", Institution{" +
                "institutionName='" + institutionName + '\'' +
                ", code='" + code + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}

