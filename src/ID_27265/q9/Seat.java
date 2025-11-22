package ID_27265.q9;

import java.util.Scanner;

public class Seat extends Passenger {
    private String seatNumber;
    private String seatType;
    Scanner sc=new Scanner(System.in);

    public Seat(int id, String createdDate, String updatedDate,
                String airlineName, String address, String contactEmail,
                String flightNumber, String destination, String departureTime,
                String passengerName, String passportNumber, String nationality,
                String seatNumber, String seatType) throws AirlineDataException {
        super(id, createdDate, updatedDate, airlineName, address, contactEmail, flightNumber, destination, departureTime, passengerName, passportNumber, nationality);
        this.sc = new Scanner(System.in);

        if (seatNumber == null || seatNumber.trim().isEmpty()) {
            throw new AirlineDataException("Seat number cannot be empty");
        }
        if (!isValidSeatType(seatType)) {
            throw new AirlineDataException("Seat type must be 'Economy' or 'Business'");
        }

        this.seatNumber = seatNumber;
        this.seatType = seatType;
    }

    public Seat() {
        super();
    }

    private boolean isValidSeatType(String seatType) {
        return seatType != null &&
                (seatType.equalsIgnoreCase("Economy") ||
                        seatType.equalsIgnoreCase("Business"));
    }

    public String getSeatNumber() { return seatNumber; }

    public void setSeatNumber(String seatNumber) {
        while (seatNumber == null || seatNumber.trim().isEmpty()) {
            System.out.print("Seat number cannot be empty. Please enter seat number again: ");
            seatNumber = sc.nextLine();
        }
        this.seatNumber = seatNumber;
    }

    public String getSeatType() { return seatType; }

    public void setSeatType(String seatType) {
        while (!isValidSeatType(seatType)) {
            System.out.print("Seat type must be 'Economy' or 'Business'. Please enter seat type again: ");
            seatType = sc.nextLine();
        }
        this.seatType = seatType;
    }
}