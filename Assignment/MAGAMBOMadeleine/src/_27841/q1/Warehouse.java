package _27841.q1;

import java.util.Date;

public class Warehouse extends Entity {
    private final String warehouseName;
    private final String location;
    private final String contactNumber;

    public Warehouse(int id, Date createdDate, Date updatedDate,
                     String warehouseName, String location, String contactNumber) {
        super(id, createdDate, updatedDate);
        this.warehouseName = requireText(warehouseName, "warehouseName");
        this.location = requireText(location, "location");
        if (contactNumber == null || !contactNumber.matches("\\d{10}")) {
            throw new IllegalArgumentException("contactNumber must be a 10-digit number");
        }
        this.contactNumber = contactNumber;
    }

    protected String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty");
        }
        return value.trim();
    }

    public String getWarehouseName() {
        return warehouseName;
    }

    public String getLocation() {
        return location;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    @Override
    public String toString() {
        return super.toString() + ", Warehouse{" +
                "warehouseName='" + warehouseName + '\'' +
                ", location='" + location + '\'' +
                ", contactNumber='" + contactNumber + '\'' +
                '}';
    }
}

