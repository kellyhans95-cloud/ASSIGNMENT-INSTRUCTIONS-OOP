package ID_27265.q5;

import java.util.Scanner;

public class Company extends Entity {
    private String companyName;
    private String address;
    private String phoneNumber;
    Scanner sc=new Scanner(System.in);

    public Company(int id, String createdDate, String updatedDate,
                   String companyName, String address, String phoneNumber) throws RentalDataException {
        super(id, java.time.LocalDate.parse(createdDate), java.time.LocalDate.parse(updatedDate));
        this.sc = new Scanner(System.in);

        // Validate and set company attributes
        if (companyName == null || companyName.trim().isEmpty()) {
            throw new RentalDataException("Company name cannot be empty");
        }
        if (address == null || address.trim().isEmpty()) {
            throw new RentalDataException("Address cannot be empty");
        }
        if (!isValidPhoneNumber(phoneNumber)) {
            throw new RentalDataException("Phone number must be exactly 10 digits");
        }

        this.companyName = companyName;
        this.address = address;
        this.phoneNumber = phoneNumber;
    }

    public Company() {

    }

    // Validation method for phone number
    private boolean isValidPhoneNumber(String phone) {
        return phone != null && phone.matches("^[0-9]{10}$");
    }

    // Getters and setters with validation
    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        while (companyName == null || companyName.trim().isEmpty()) {
            System.out.print("Company name cannot be empty. Please enter company name again: ");
            companyName = sc.nextLine();
        }
        this.companyName = companyName;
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
            System.out.print("Phone number must be exactly 10 digits. Please enter phone number again: ");
            phoneNumber = sc.nextLine();
        }
        this.phoneNumber = phoneNumber;
    }
}