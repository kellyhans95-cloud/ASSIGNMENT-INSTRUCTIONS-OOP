package ID_27265.q7;

import java.util.Scanner;

public class Agency extends Entity {
    private String agencyName;
    private String location;
    private String phoneNumber;
    Scanner sc=new Scanner(System.in);

    public Agency(int id, String createdDate, String updatedDate,
                  String agencyName, String location, String phoneNumber) throws RealEstateDataException {
        super(id, java.time.LocalDate.parse(createdDate), java.time.LocalDate.parse(updatedDate));
        this.sc = new Scanner(System.in);

        if (agencyName == null || agencyName.trim().isEmpty()) {
            throw new RealEstateDataException("Agency name cannot be empty");
        }
        if (location == null || location.trim().isEmpty()) {
            throw new RealEstateDataException("Location cannot be empty");
        }
        if (!isValidPhoneNumber(phoneNumber)) {
            throw new RealEstateDataException("Invalid phone number format");
        }

        this.agencyName = agencyName;
        this.location = location;
        this.phoneNumber = phoneNumber;
    }

    public Agency() {
        super();
    }

    private boolean isValidPhoneNumber(String phone) {
        return phone != null && phone.matches("^[0-9]{10}$");
    }

    public String getAgencyName() { return agencyName; }

    public void setAgencyName(String agencyName) {
        while (agencyName == null || agencyName.trim().isEmpty()) {
            System.out.print("Agency name cannot be empty. Please enter agency name again: ");
            agencyName = sc.nextLine();
        }
        this.agencyName = agencyName;
    }

    public String getLocation() { return location; }

    public void setLocation(String location) {
        while (location == null || location.trim().isEmpty()) {
            System.out.print("Location cannot be empty. Please enter location again: ");
            location = sc.nextLine();
        }
        this.location = location;
    }

    public String getPhoneNumber() { return phoneNumber; }

    public void setPhoneNumber(String phoneNumber) {
        while (!isValidPhoneNumber(phoneNumber)) {
            System.out.print("Phone number must be 10 digits. Please enter phone number again: ");
            phoneNumber = sc.nextLine();
        }
        this.phoneNumber = phoneNumber;
    }
}