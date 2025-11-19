package _27841.q2;

import java.util.Date;

public class Pilot extends Flight {
    private final String pilotName;
    private final String licenseNumber;
    private final int experienceYears;

    public Pilot(int id, Date createdDate, Date updatedDate,
                 String airportName, String code, String location,
                 String airlineName, String airlineCode, String contactEmail,
                 String flightNumber, String departure, String destination, double baseFare,
                 String pilotName, String licenseNumber, int experienceYears) {
        super(id, createdDate, updatedDate, airportName, code, location,
                airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare);
        this.pilotName = requireText(pilotName, "pilotName");
        this.licenseNumber = requireText(licenseNumber, "licenseNumber");
        if (experienceYears < 2) {
            throw new IllegalArgumentException("experienceYears must be at least 2");
        }
        this.experienceYears = experienceYears;
    }

    public String getPilotName() {
        return pilotName;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    @Override
    public String toString() {
        return super.toString() + ", Pilot{" +
                "pilotName='" + pilotName + '\'' +
                ", licenseNumber='" + licenseNumber + '\'' +
                ", experienceYears=" + experienceYears +
                '}';
    }
}

