package _27841.q2;

import java.util.Date;

public final class Ticket extends Payment {
    private final String ticketNumber;
    private final Date issueDate;
    private final double taxes;
    private final double discounts;

    public Ticket(int id, Date createdDate, Date updatedDate,
                  String airportName, String code, String location,
                  String airlineName, String airlineCode, String contactEmail,
                  String flightNumber, String departure, String destination, double baseFare,
                  String pilotName, String licenseNumber, int experienceYears,
                  String crewName, String role, String shift,
                  String passengerName, int age, String gender, String contact,
                  Date bookingDate, String seatNumber, String travelClass,
                  Date paymentDate, String paymentMethod, double amountPaid,
                  String ticketNumber, Date issueDate, double taxes, double discounts) {
        super(id, createdDate, updatedDate, airportName, code, location,
                airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears,
                crewName, role, shift,
                passengerName, age, gender, contact,
                bookingDate, seatNumber, travelClass,
                paymentDate, paymentMethod, amountPaid);
        this.ticketNumber = requireText(ticketNumber, "ticketNumber");
        this.issueDate = requireDate(issueDate, "issueDate");
        if (taxes < 0) {
            throw new IllegalArgumentException("taxes cannot be negative");
        }
        if (discounts < 0) {
            throw new IllegalArgumentException("discounts cannot be negative");
        }
        this.taxes = taxes;
        this.discounts = discounts;
    }

    public String getTicketNumber() {
        return ticketNumber;
    }

    public Date getIssueDate() {
        return new Date(issueDate.getTime());
    }

    public double getTaxes() {
        return taxes;
    }

    public double getDiscounts() {
        return discounts;
    }

    public double calculateFare() {
        return getBaseFare() + taxes - discounts;
    }

    @Override
    public String toString() {
        return super.toString() + ", Ticket{" +
                "ticketNumber='" + ticketNumber + '\'' +
                ", issueDate=" + formatDate(issueDate) +
                ", taxes=" + taxes +
                ", discounts=" + discounts +
                ", finalFare=" + String.format("%.2f", calculateFare()) +
                '}';
    }
}

