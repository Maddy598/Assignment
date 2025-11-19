package _27841.q2;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class FlightBookingMain {
    private static final String STUDENT_ID = "27841";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setLenient(false);

        try {
            System.out.println("Enter Flight Details");
            int id = readInt(scanner, "Entity ID (>0): ");
            Date createdDate = readDate(scanner, sdf, "Created Date (yyyy-MM-dd): ");
            Date updatedDate = readDate(scanner, sdf, "Updated Date (yyyy-MM-dd): ");
            String airportName = readText(scanner, "Airport Name: ");
            String airportCode = readText(scanner, "Airport Code (3 uppercase letters): ");
            String airportLocation = readText(scanner, "Airport Location: ");
            String airlineName = readText(scanner, "Airline Name: ");
            String airlineCode = readText(scanner, "Airline Code (2-4 letters): ");
            String airlineEmail = readText(scanner, "Airline Contact Email: ");
            String flightNumber = readText(scanner, "Flight Number: ");
            String departure = readText(scanner, "Departure: ");
            String destination = readText(scanner, "Destination: ");
            double baseFare = readDouble(scanner, "Base Fare (>0): ");

            Flight flight = new Flight(
                    id, createdDate, updatedDate,
                    airportName, airportCode, airportLocation,
                    airlineName, airlineCode, airlineEmail,
                    flightNumber, departure, destination, baseFare
            );

            System.out.println("\nEnter Crew and Passenger Details");
            String pilotName = readText(scanner, "Pilot Name: ");
            String licenseNumber = readText(scanner, "Pilot License Number: ");
            int experienceYears = readInt(scanner, "Pilot Experience Years (>=2): ");
            String crewName = readText(scanner, "Cabin Crew Name: ");
            String crewRole = readText(scanner, "Cabin Crew Role: ");
            String crewShift = readText(scanner, "Cabin Crew Shift (Day/Night): ");
            String passengerName = readText(scanner, "Passenger Name: ");
            int passengerAge = readInt(scanner, "Passenger Age (>0): ");
            String passengerGender = readText(scanner, "Passenger Gender (Male/Female/Other): ");
            String passengerContact = readText(scanner, "Passenger Contact: ");

            System.out.println("\nEnter Booking and Payment Details");
            Date bookingDate = readDate(scanner, sdf, "Booking Date (yyyy-MM-dd): ");
            String seatNumber = readText(scanner, "Seat Number: ");
            String travelClass = readText(scanner, "Travel Class (Economy/Business/First): ");
            Date paymentDate = readDate(scanner, sdf, "Payment Date (yyyy-MM-dd): ");
            String paymentMethod = readText(scanner, "Payment Method: ");
            double amountPaid = readDouble(scanner, "Amount Paid (>0): ");

            System.out.println("\nEnter Ticket Details");
            String ticketNumber = readText(scanner, "Ticket Number: ");
            Date issueDate = readDate(scanner, sdf, "Issue Date (yyyy-MM-dd): ");
            double taxes = readDouble(scanner, "Taxes (>=0): ");
            double discounts = readDouble(scanner, "Discounts (>=0): ");

            Ticket ticket = new Ticket(
                    id, createdDate, updatedDate,
                    airportName, airportCode, airportLocation,
                    airlineName, airlineCode, airlineEmail,
                    flightNumber, departure, destination, baseFare,
                    pilotName, licenseNumber, experienceYears,
                    crewName, crewRole, crewShift,
                    passengerName, passengerAge, passengerGender, passengerContact,
                    bookingDate, seatNumber, travelClass,
                    paymentDate, paymentMethod, amountPaid,
                    ticketNumber, issueDate, taxes, discounts
            );

            printWithId(flight.toString());
            printWithId(ticket.toString());
            printWithId("Calculated Fare: " + String.format("%.2f", ticket.calculateFare()));
        } catch (ParseException | IllegalArgumentException ex) {
            printWithId("Error: " + ex.getMessage());
        } finally {
            scanner.close();
        }
    }

    private static void printWithId(String message) {
        System.out.println(STUDENT_ID + " " + message);
    }

    private static String readText(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int readInt(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return Integer.parseInt(scanner.nextLine().trim());
    }

    private static double readDouble(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return Double.parseDouble(scanner.nextLine().trim());
    }

    private static Date readDate(Scanner scanner, SimpleDateFormat sdf, String prompt) throws ParseException {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        return sdf.parse(input);
    }
}

