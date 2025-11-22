package ID_27265.q9;

import java.util.Scanner;

public class Passenger extends Flight {
    private String passengerName;
    private String passportNumber;
    private String nationality;
    Scanner sc=new Scanner(System.in);

    public Passenger(int id, String createdDate, String updatedDate,
                     String airlineName, String address, String contactEmail,
                     String flightNumber, String destination, String departureTime,
                     String passengerName, String passportNumber, String nationality) throws AirlineDataException {
        super(id, createdDate, updatedDate, airlineName, address, contactEmail, flightNumber, destination, departureTime);
        this.sc = new Scanner(System.in);

        if (passengerName == null || passengerName.trim().isEmpty()) {
            throw new AirlineDataException("Passenger name cannot be empty");
        }
        if (passportNumber == null || passportNumber.trim().isEmpty()) {
            throw new AirlineDataException("Passport number cannot be empty");
        }
        if (nationality == null || nationality.trim().isEmpty()) {
            throw new AirlineDataException("Nationality cannot be empty");
        }

        this.passengerName = passengerName;
        this.passportNumber = passportNumber;
        this.nationality = nationality;
    }

    public Passenger() {
        super();
    }

    public String getPassengerName() { return passengerName; }

    public void setPassengerName(String passengerName) {
        while (passengerName == null || passengerName.trim().isEmpty()) {
            System.out.print("Passenger name cannot be empty. Please enter passenger name again: ");
            passengerName = sc.nextLine();
        }
        this.passengerName = passengerName;
    }

    public String getPassportNumber() { return passportNumber; }

    public void setPassportNumber(String passportNumber) {
        while (passportNumber == null || passportNumber.trim().isEmpty()) {
            System.out.print("Passport number cannot be empty. Please enter passport number again: ");
            passportNumber = sc.nextLine();
        }
        this.passportNumber = passportNumber;
    }

    public String getNationality() { return nationality; }

    public void setNationality(String nationality) {
        while (nationality == null || nationality.trim().isEmpty()) {
            System.out.print("Nationality cannot be empty. Please enter nationality again: ");
            nationality = sc.nextLine();
        }
        this.nationality = nationality;
    }
}