package ID_27265.q9;

import ID_27265.q3.Entity;

import java.time.LocalDate;

public class TicketRecord extends Invoice {
    public TicketRecord(int id, String createdDate, String updatedDate,
                        String airlineName, String address, String contactEmail,
                        String flightNumber, String destination, String departureTime,
                        String passengerName, String passportNumber, String nationality,
                        String seatNumber, String seatType,
                        String ticketNumber, double price,
                        double baggageWeight, double baggageFee,
                        LocalDate paymentDate, String paymentMode) throws AirlineDataException {
        super(id, createdDate, updatedDate, airlineName, address, contactEmail, flightNumber, destination, departureTime, passengerName, passportNumber, nationality, seatNumber, seatType, ticketNumber, price, baggageWeight, baggageFee, paymentDate, paymentMode);
    }

    public TicketRecord() {
        super();
    }

    // Override generateInvoice method
    @Override
    public double generateInvoice() {
        return getPrice() + getBaggageFee();
    }

    // Display ticket record
    public void displayTicketRecord() {
        System.out.println("\n=== TICKET RECORD ===");
        System.out.println("Airline: " + getAirlineName());
        System.out.println("Flight: " + getFlightNumber() + " to " + getDestination());
        System.out.println("Departure: " + getDepartureTime());
        System.out.println("Passenger: " + getPassengerName() + " (" + getNationality() + ")");
        System.out.println("Passport: " + getPassportNumber());
        System.out.println("Seat: " + getSeatNumber() + " - " + getSeatType());
        System.out.println("Ticket: " + getTicketNumber());
        System.out.println("Price: $" + getPrice());
        System.out.println("Baggage: " + getBaggageWeight() + "kg - Fee: $" + getBaggageFee());
        System.out.println("Total Fare: $" + generateInvoice());
        System.out.println("Payment: " + getPaymentMode() + " on " + getPaymentDate());
        System.out.println("=====================");
        System.out.println("===           ID: "+new Entity().getId(27265)+"         ===");
    }
}