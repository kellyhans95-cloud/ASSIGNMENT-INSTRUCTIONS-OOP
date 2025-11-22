package ID_27265.q9;

import ID_27265.q3.Entity;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        TicketRecord record = new TicketRecord();

        System.out.println("== AIRLINE TICKETING SYSTEM ==");
        System.out.println("===           ID: "+new Entity().getId(27265)+"         ===");
        // Read Airline data
        System.out.print("Enter Airline Name: ");
        record.setAirlineName(sc.nextLine());

        System.out.print("Enter Address: ");
        record.setAddress(sc.nextLine());

        System.out.print("Enter Contact Email: ");
        record.setContactEmail(sc.nextLine());

        // Read Flight data
        System.out.print("Enter Flight Number: ");
        record.setFlightNumber(sc.nextLine());

        System.out.print("Enter Destination: ");
        record.setDestination(sc.nextLine());

        System.out.print("Enter Departure Time: ");
        record.setDepartureTime(sc.nextLine());

        // Read Passenger data
        System.out.print("Enter Passenger Name: ");
        record.setPassengerName(sc.nextLine());

        System.out.print("Enter Passport Number: ");
        record.setPassportNumber(sc.nextLine());

        System.out.print("Enter Nationality: ");
        record.setNationality(sc.nextLine());

        // Read Seat data
        System.out.print("Enter Seat Number: ");
        record.setSeatNumber(sc.nextLine());

        System.out.print("Enter Seat Type (Economy/Business): ");
        record.setSeatType(sc.nextLine());

        // Read Ticket data
        System.out.print("Enter Ticket Number: ");
        record.setTicketNumber(sc.nextLine());

        System.out.print("Enter Price: ");
        record.setPrice(sc.nextDouble());
        sc.nextLine();

        // Read Baggage data
        System.out.print("Enter Baggage Weight (kg): ");
        record.setBaggageWeight(sc.nextDouble());
        sc.nextLine();

        System.out.print("Enter Baggage Fee: ");
        record.setBaggageFee(sc.nextDouble());
        sc.nextLine();

        // Read Payment data
        System.out.print("Enter Payment Date (YYYY-MM-DD): ");
        record.setPaymentDate(java.time.LocalDate.parse(sc.nextLine()));

        System.out.print("Enter Payment Mode: ");
        record.setPaymentMode(sc.nextLine());

        // Display ticket record
        System.out.println("\n" + "=".repeat(40));
        record.displayTicketRecord();

        sc.close();
    }
}