package _27841.q2;

import java.util.Date;

public class CabinCrew extends Pilot {
    private final String crewName;
    private final String role;
    private final String shift;

    public CabinCrew(int id, Date createdDate, Date updatedDate,
                     String airportName, String code, String location,
                     String airlineName, String airlineCode, String contactEmail,
                     String flightNumber, String departure, String destination, double baseFare,
                     String pilotName, String licenseNumber, int experienceYears,
                     String crewName, String role, String shift) {
        super(id, createdDate, updatedDate, airportName, code, location,
                airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears);
        this.crewName = requireText(crewName, "crewName");
        this.role = requireText(role, "role");
        if (shift == null || !(shift.equalsIgnoreCase("Day") || shift.equalsIgnoreCase("Night"))) {
            throw new IllegalArgumentException("shift must be 'Day' or 'Night'");
        }
        this.shift = shift;
    }

    public String getCrewName() {
        return crewName;
    }

    public String getRole() {
        return role;
    }

    public String getShift() {
        return shift;
    }

    @Override
    public String toString() {
        return super.toString() + ", CabinCrew{" +
                "crewName='" + crewName + '\'' +
                ", role='" + role + '\'' +
                ", shift='" + shift + '\'' +
                '}';
    }
}

