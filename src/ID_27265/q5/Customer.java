package ID_27265.q5;

import java.util.Scanner;

public class Customer extends Vehicle {
    private String customerName;
    private String licenseNumber;
    private String contactNumber;
    Scanner sc;

    public Customer(int id, String createdDate, String updatedDate,
                    String companyName, String address, String phoneNumber,
                    String branchName, String locationCode,
                    String vehicleType, String registrationNumber, double dailyRate,
                    String customerName, String licenseNumber, String contactNumber) throws RentalDataException {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber, branchName, locationCode, vehicleType, registrationNumber, dailyRate);
        this.sc = new Scanner(System.in);

        // Validate and set customer attributes
        if (customerName == null || customerName.trim().isEmpty()) {
            throw new RentalDataException("Customer name cannot be empty");
        }
        if (licenseNumber == null || licenseNumber.trim().isEmpty()) {
            throw new RentalDataException("License number cannot be empty");
        }
        if (!isValidContactNumber(contactNumber)) {
            throw new RentalDataException("Contact number must be exactly 10 digits");
        }

        this.customerName = customerName;
        this.licenseNumber = licenseNumber;
        this.contactNumber = contactNumber;
    }

    public Customer() {
        super();
    }

    // Validation method for contact number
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

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        while (licenseNumber == null || licenseNumber.trim().isEmpty()) {
            System.out.print("License number cannot be empty. Please enter license number again: ");
            licenseNumber = sc.nextLine();
        }
        this.licenseNumber = licenseNumber;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        while (!isValidContactNumber(contactNumber)) {
            System.out.print("Contact number must be exactly 10 digits. Please enter contact number again: ");
            contactNumber = sc.nextLine();
        }
        this.contactNumber = contactNumber;
    }
}