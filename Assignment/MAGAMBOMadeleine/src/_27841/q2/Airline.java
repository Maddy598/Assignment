package _27841.q2;

import java.util.Date;

public class Airline extends Airport {
    private final String airlineName;
    private final String airlineCode;
    private final String contactEmail;

    public Airline(int id, Date createdDate, Date updatedDate,
                   String airportName, String code, String location,
                   String airlineName, String airlineCode, String contactEmail) {
        super(id, createdDate, updatedDate, airportName, code, location);
        this.airlineName = requireText(airlineName, "airlineName");
        if (airlineCode == null || !airlineCode.matches("[A-Za-z]{2,4}")) {
            throw new IllegalArgumentException("airlineCode must be 2 to 4 letters");
        }
        this.airlineCode = airlineCode;
        if (contactEmail == null || !contactEmail.matches("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$")) {
            throw new IllegalArgumentException("contactEmail must be a valid email address");
        }
        this.contactEmail = contactEmail;
    }

    public String getAirlineName() {
        return airlineName;
    }

    public String getAirlineCode() {
        return airlineCode;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    @Override
    public String toString() {
        return super.toString() + ", Airline{" +
                "airlineName='" + airlineName + '\'' +
                ", airlineCode='" + airlineCode + '\'' +
                ", contactEmail='" + contactEmail + '\'' +
                '}';
    }
}

