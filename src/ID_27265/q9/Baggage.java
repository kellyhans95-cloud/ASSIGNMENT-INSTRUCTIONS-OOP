package ID_27265.q9;

import java.util.Scanner;

public class Baggage extends Ticket {
    private double baggageWeight;
    private double baggageFee;
    Scanner sc=new Scanner(System.in);

    public Baggage(int id, String createdDate, String updatedDate,
                   String airlineName, String address, String contactEmail,
                   String flightNumber, String destination, String departureTime,
                   String passengerName, String passportNumber, String nationality,
                   String seatNumber, String seatType,
                   String ticketNumber, double price,
                   double baggageWeight, double baggageFee) throws AirlineDataException {
        super(id, createdDate, updatedDate, airlineName, address, contactEmail, flightNumber, destination, departureTime, passengerName, passportNumber, nationality, seatNumber, seatType, ticketNumber, price);
        this.sc = new Scanner(System.in);

        if (baggageWeight < 0) {
            throw new AirlineDataException("Baggage weight cannot be negative");
        }
        if (baggageFee < 0) {
            throw new AirlineDataException("Baggage fee cannot be negative");
        }

        this.baggageWeight = baggageWeight;
        this.baggageFee = baggageFee;
    }

    public Baggage() {
        super();
    }

    public double getBaggageWeight() { return baggageWeight; }

    public void setBaggageWeight(double baggageWeight) {
        while (true) {
            try {
                if (baggageWeight < 0) {
                    System.out.print("Baggage weight cannot be negative. Please enter baggage weight again: ");
                    baggageWeight = Double.parseDouble(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for baggage weight: ");
            }
        }
        this.baggageWeight = baggageWeight;
    }

    public double getBaggageFee() { return baggageFee; }

    public void setBaggageFee(double baggageFee) {
        while (true) {
            try {
                if (baggageFee < 0) {
                    System.out.print("Baggage fee cannot be negative. Please enter baggage fee again: ");
                    baggageFee = Double.parseDouble(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for baggage fee: ");
            }
        }
        this.baggageFee = baggageFee;
    }
}