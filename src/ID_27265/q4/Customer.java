package ID_27265.q4;

import java.util.Scanner;

public class Customer extends Room {
    private String customerName;
    private String customerEmail;
    private String contactNumber;

    public Customer(int id, String createdDate, String updatedDate,
                    String hotelName, String address, String phoneNumber, String email,
                    String roomNumber, String roomType, double pricePerNight,
                    String customerName, String customerEmail, String contactNumber) throws HotelDataException {
        super(id, createdDate, updatedDate, hotelName, address, phoneNumber, email, roomNumber, roomType, pricePerNight);
        this.sc = new Scanner(System.in);

        // Validate and set customer attributes
        if (customerName == null || customerName.trim().isEmpty()) {
            throw new HotelDataException("Customer name cannot be empty");
        }
        if (!isValidCustomerEmail(customerEmail)) {
            throw new HotelDataException("Customer email must be a valid @gmail.com address");
        }
        if (!isValidContactNumber(contactNumber)) {
            throw new HotelDataException("Contact number must be exactly 10 digits (0-9)");
        }

        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.contactNumber = contactNumber;
    }

    public Customer() {
        super();
    }

    // Validation methods
    private boolean isValidCustomerEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9+_.-]+@gmail\\.com$");
    }

    private boolean isValidContactNumber(String phone) {
        return phone != null && phone.matches("^[0-9]{10}$");
    }

    // Getters and setters with validation
    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        while (customerName == null || customerName.trim().isEmpty()) {
            System.out.print("Customer name cannot be empty. Please enter customer name again: ");
            customerName = sc.nextLine();
        }
        this.customerName = customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        while (!isValidCustomerEmail(customerEmail)) {
            System.out.print("Customer email must be a valid @gmail.com address. Please enter email again: ");
            customerEmail = sc.nextLine();
        }
        this.customerEmail = customerEmail;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        while (!isValidContactNumber(contactNumber)) {
            System.out.print("Contact number must be exactly 10 digits (0-9). Please enter contact number again: ");
            contactNumber = sc.nextLine();
        }
        this.contactNumber = contactNumber;
    }
}