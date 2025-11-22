package ID_27265.q9;

import java.time.LocalDate;
import java.util.Scanner;

public class Invoice extends Payment {
    private double totalFare;
    Scanner sc;

    public Invoice(int id, String createdDate, String updatedDate,
                   String airlineName, String address, String contactEmail,
                   String flightNumber, String destination, String departureTime,
                   String passengerName, String passportNumber, String nationality,
                   String seatNumber, String seatType,
                   String ticketNumber, double price,
                   double baggageWeight, double baggageFee,
                   LocalDate paymentDate, String paymentMode) throws AirlineDataException {
        super(id, createdDate, updatedDate, airlineName, address, contactEmail, flightNumber, destination, departureTime, passengerName, passportNumber, nationality, seatNumber, seatType, ticketNumber, price, baggageWeight, baggageFee, paymentDate, paymentMode);
        this.sc = new Scanner(System.in);

        this.totalFare = generateInvoice();

        if (totalFare <= 0) {
            throw new AirlineDataException("Total fare must be greater than 0");
        }
    }

    public Invoice() {
        super();
    }

    public double generateInvoice() {
        return getPrice() + getBaggageFee();
    }

    public double getTotalFare() { return totalFare; }

    public void setTotalFare(double totalFare) {
        while (true) {
            try {
                if (totalFare <= 0) {
                    System.out.print("Total fare must be greater than 0. Please enter total fare again: ");
                    totalFare = Double.parseDouble(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for total fare: ");
            }
        }
        this.totalFare = totalFare;
    }
}