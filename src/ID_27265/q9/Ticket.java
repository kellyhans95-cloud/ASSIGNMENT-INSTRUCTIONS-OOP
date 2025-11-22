package ID_27265.q9;

import java.util.Scanner;

public class Ticket extends Seat {
    private String ticketNumber;
    private double price;
    Scanner sc=new Scanner(System.in);

    public Ticket(int id, String createdDate, String updatedDate,
                  String airlineName, String address, String contactEmail,
                  String flightNumber, String destination, String departureTime,
                  String passengerName, String passportNumber, String nationality,
                  String seatNumber, String seatType,
                  String ticketNumber, double price) throws AirlineDataException {
        super(id, createdDate, updatedDate, airlineName, address, contactEmail, flightNumber, destination, departureTime, passengerName, passportNumber, nationality, seatNumber, seatType);
        this.sc = new Scanner(System.in);

        if (ticketNumber == null || ticketNumber.trim().isEmpty()) {
            throw new AirlineDataException("Ticket number cannot be empty");
        }
        if (price <= 0) {
            throw new AirlineDataException("Price must be greater than 0");
        }

        this.ticketNumber = ticketNumber;
        this.price = price;
    }

    public Ticket() {
        super();
    }

    public String getTicketNumber() { return ticketNumber; }

    public void setTicketNumber(String ticketNumber) {
        while (ticketNumber == null || ticketNumber.trim().isEmpty()) {
            System.out.print("Ticket number cannot be empty. Please enter ticket number again: ");
            ticketNumber = sc.nextLine();
        }
        this.ticketNumber = ticketNumber;
    }

    public double getPrice() { return price; }

    public void setPrice(double price) {
        while (true) {
            try {
                if (price <= 0) {
                    System.out.print("Price must be greater than 0. Please enter price again: ");
                    price = Double.parseDouble(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for price: ");
            }
        }
        this.price = price;
    }
}