package ID_27265.q9;

import java.util.Scanner;

public class Airline extends Entity {
    private String airlineName;
    private String address;
    private String contactEmail;
    Scanner sc=new Scanner(System.in);

    public Airline(int id, String createdDate, String updatedDate,
                   String airlineName, String address, String contactEmail) throws AirlineDataException {
        super(id, java.time.LocalDate.parse(createdDate), java.time.LocalDate.parse(updatedDate));
        this.sc = new Scanner(System.in);

        if (airlineName == null || airlineName.trim().isEmpty()) {
            throw new AirlineDataException("Airline name cannot be empty");
        }
        if (address == null || address.trim().isEmpty()) {
            throw new AirlineDataException("Address cannot be empty");
        }
        if (!isValidEmail(contactEmail)) {
            throw new AirlineDataException("Invalid email format");
        }

        this.airlineName = airlineName;
        this.address = address;
        this.contactEmail = contactEmail;
    }

    public Airline() {
        super();
    }

    private boolean isValidEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }

    public String getAirlineName() { return airlineName; }

    public void setAirlineName(String airlineName) {
        while (airlineName == null || airlineName.trim().isEmpty()) {
            System.out.print("Airline name cannot be empty. Please enter airline name again: ");
            airlineName = sc.nextLine();
        }
        this.airlineName = airlineName;
    }

    public String getAddress() { return address; }

    public void setAddress(String address) {
        while (address == null || address.trim().isEmpty()) {
            System.out.print("Address cannot be empty. Please enter address again: ");
            address = sc.nextLine();
        }
        this.address = address;
    }

    public String getContactEmail() { return contactEmail; }

    public void setContactEmail(String contactEmail) {
        while (!isValidEmail(contactEmail)) {
            System.out.print("Invalid email format( @gmail.com). Please enter contact email again: ");
            contactEmail = sc.nextLine();
        }
        this.contactEmail = contactEmail;
    }
}