package _27841.q2;

import java.util.Date;

public class Payment extends Booking {
    private final Date paymentDate;
    private final String paymentMethod;
    private final double amountPaid;

    public Payment(int id, Date createdDate, Date updatedDate,
                   String airportName, String code, String location,
                   String airlineName, String airlineCode, String contactEmail,
                   String flightNumber, String departure, String destination, double baseFare,
                   String pilotName, String licenseNumber, int experienceYears,
                   String crewName, String role, String shift,
                   String passengerName, int age, String gender, String contact,
                   Date bookingDate, String seatNumber, String travelClass,
                   Date paymentDate, String paymentMethod, double amountPaid) {
        super(id, createdDate, updatedDate, airportName, code, location,
                airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears,
                crewName, role, shift,
                passengerName, age, gender, contact,
                bookingDate, seatNumber, travelClass);
        this.paymentDate = requireDate(paymentDate, "paymentDate");
        this.paymentMethod = requireText(paymentMethod, "paymentMethod");
        if (amountPaid <= 0) {
            throw new IllegalArgumentException("amountPaid must be greater than 0");
        }
        this.amountPaid = amountPaid;
    }

    public Date getPaymentDate() {
        return new Date(paymentDate.getTime());
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    @Override
    public String toString() {
        return super.toString() + ", Payment{" +
                "paymentDate=" + formatDate(paymentDate) +
                ", paymentMethod='" + paymentMethod + '\'' +
                ", amountPaid=" + amountPaid +
                '}';
    }
}

