package ID_27265.q9;

import java.time.LocalDate;
import java.util.Scanner;

public class Payment extends Baggage {
    private LocalDate paymentDate;
    private String paymentMode;
    Scanner sc=new Scanner(System.in);

    public Payment(int id, String createdDate, String updatedDate,
                   String airlineName, String address, String contactEmail,
                   String flightNumber, String destination, String departureTime,
                   String passengerName, String passportNumber, String nationality,
                   String seatNumber, String seatType,
                   String ticketNumber, double price,
                   double baggageWeight, double baggageFee,
                   LocalDate paymentDate, String paymentMode) throws AirlineDataException {
        super(id, createdDate, updatedDate, airlineName, address, contactEmail, flightNumber, destination, departureTime, passengerName, passportNumber, nationality, seatNumber, seatType, ticketNumber, price, baggageWeight, baggageFee);
        this.sc = new Scanner(System.in);

        if (paymentDate == null) {
            throw new AirlineDataException("Payment date cannot be null");
        }
        if (paymentMode == null || paymentMode.trim().isEmpty()) {
            throw new AirlineDataException("Payment mode cannot be empty");
        }

        this.paymentDate = paymentDate;
        this.paymentMode = paymentMode;
    }

    public Payment() {
        super();
    }

    public LocalDate getPaymentDate() { return paymentDate; }

    public void setPaymentDate(LocalDate paymentDate) {
        while (paymentDate == null) {
            System.out.print("Payment date cannot be null. Please enter payment date (YYYY-MM-DD): ");
            String input = sc.nextLine();
            try {
                paymentDate = LocalDate.parse(input);
            } catch (Exception e) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            }
        }
        this.paymentDate = paymentDate;
    }

    public String getPaymentMode() { return paymentMode; }

    public void setPaymentMode(String paymentMode) {
        while (paymentMode == null || paymentMode.trim().isEmpty()) {
            System.out.print("Payment mode cannot be empty. Please enter payment mode again: ");
            paymentMode = sc.nextLine();
        }
        this.paymentMode = paymentMode;
    }
}