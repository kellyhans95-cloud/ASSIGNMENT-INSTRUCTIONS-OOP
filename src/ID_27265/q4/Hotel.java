package ID_27265.q4;

import java.util.Scanner;

public class Hotel extends Entity {
    private String hotelName;
    private String address;
    private String phoneNumber;
    private String email;

    Scanner sc=new Scanner(System.in);

    public Hotel(int id, String createdDate, String updatedDate, String hotelName, String address, String phoneNumber, String email) throws HotelDataException {
        super(id, java.time.LocalDate.parse(createdDate), java.time.LocalDate.parse(updatedDate));
        this.sc = new Scanner(System.in);

        // Validate and set hotel attributes
        if (hotelName == null || hotelName.trim().isEmpty()) {
            throw new HotelDataException("Hotel name cannot be empty");
        }
        if (address == null || address.trim().isEmpty()) {
            throw new HotelDataException("Address cannot be empty");
        }
        if (!isValidPhoneNumber(phoneNumber)) {
            throw new HotelDataException("Phone number must be exactly 10 digits (0-9)");
        }
        if (!isValidEmail(email)) {
            throw new HotelDataException("Email must be a valid @gmail.com address");
        }

        this.hotelName = hotelName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public Hotel() {
        super();
    }

    // Validation methods
    private boolean isValidPhoneNumber(String phone) {
        return phone != null && phone.matches("^[0-9]{10}$");
    }

    private boolean isValidEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9+_.-]+@gmail\\.com$");
    }

    // Getters and setters with validation
    public String getHotelName() {
        return hotelName;
    }

    public void setHotelName(String hotelName) {
        while (hotelName == null || hotelName.trim().isEmpty()) {
            System.out.print("Hotel name cannot be empty. Please enter hotel name again: ");
            hotelName = sc.nextLine();
        }
        this.hotelName = hotelName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        while (address == null || address.trim().isEmpty()) {
            System.out.print("Address cannot be empty. Please enter address again: ");
            address = sc.nextLine();
        }
        this.address = address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        while (!isValidPhoneNumber(phoneNumber)) {
            System.out.print("Phone number must be exactly 10 digits (0-9). Please enter phone number again: ");
            phoneNumber = sc.nextLine();
        }
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        while (!isValidEmail(email)) {
            System.out.print("Email must be a valid @gmail.com address. Please enter email again: ");
            email = sc.nextLine();
        }
        this.email = email;
    }
}