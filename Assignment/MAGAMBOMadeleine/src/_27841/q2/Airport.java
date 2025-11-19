package _27841.q2;

import java.util.Date;

public class Airport extends Entity {
    private final String airportName;
    private final String code;
    private final String location;

    public Airport(int id, Date createdDate, Date updatedDate,
                   String airportName, String code, String location) {
        super(id, createdDate, updatedDate);
        this.airportName = requireText(airportName, "airportName");
        if (code == null || !code.matches("[A-Z]{3}")) {
            throw new IllegalArgumentException("code must be 3 uppercase letters");
        }
        this.code = code;
        this.location = requireText(location, "location");
    }

    public String getAirportName() {
        return airportName;
    }

    public String getCode() {
        return code;
    }

    public String getLocation() {
        return location;
    }

    @Override
    public String toString() {
        return super.toString() + ", Airport{" +
                "airportName='" + airportName + '\'' +
                ", code='" + code + '\'' +
                ", location='" + location + '\'' +
                '}';
    }
}

