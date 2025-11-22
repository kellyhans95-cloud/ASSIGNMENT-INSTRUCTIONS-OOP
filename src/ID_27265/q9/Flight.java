package ID_27265.q9;

import java.util.Scanner;

public class Flight extends Airline {
    private String flightNumber;
    private String destination;
    private String departureTime;
    Scanner sc=new Scanner(System.in);

    public Flight(int id, String createdDate, String updatedDate,
                  String airlineName, String address, String contactEmail,
                  String flightNumber, String destination, String departureTime) throws AirlineDataException {
        super(id, createdDate, updatedDate, airlineName, address, contactEmail);
        this.sc = new Scanner(System.in);

        if (flightNumber == null || flightNumber.trim().isEmpty()) {
            throw new AirlineDataException("Flight number cannot be empty");
        }
        if (destination == null || destination.trim().isEmpty()) {
            throw new AirlineDataException("Destination cannot be empty");
        }
        if (departureTime == null || departureTime.trim().isEmpty()) {
            throw new AirlineDataException("Departure time cannot be empty");
        }

        this.flightNumber = flightNumber;
        this.destination = destination;
        this.departureTime = departureTime;
    }

    public Flight() {
        super();
    }

    public String getFlightNumber() { return flightNumber; }

    public void setFlightNumber(String flightNumber) {
        while (flightNumber == null || flightNumber.trim().isEmpty()) {
            System.out.print("Flight number cannot be empty. Please enter flight number again: ");
            flightNumber = sc.nextLine();
        }
        this.flightNumber = flightNumber;
    }

    public String getDestination() { return destination; }

    public void setDestination(String destination) {
        while (destination == null || destination.trim().isEmpty()) {
            System.out.print("Destination cannot be empty. Please enter destination again: ");
            destination = sc.nextLine();
        }
        this.destination = destination;
    }

    public String getDepartureTime() { return departureTime; }

    public void setDepartureTime(String departureTime) {
        while (departureTime == null || departureTime.trim().isEmpty()) {
            System.out.print("Departure time cannot be empty. Please enter departure time again: ");
            departureTime = sc.nextLine();
        }
        this.departureTime = departureTime;
    }
}