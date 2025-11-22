package ID_27265.q2;

import java.util.Scanner;

public class School extends Entity {
    private String schoolName;
    private String address;
    private String phoneNumber;
    private String email;
    Scanner sc=new Scanner(System.in);

    public School(int id, String createdDate, String updatedDate,
                  String schoolName, String address, String phoneNumber, String email) throws SchoolDataException {
        super(id, java.time.LocalDate.parse(createdDate), java.time.LocalDate.parse(updatedDate));
        this.sc = new Scanner(System.in);

        if (schoolName == null || schoolName.trim().isEmpty()) {
            throw new SchoolDataException("School name cannot be empty");
        }
        if (address == null || address.trim().isEmpty()) {
            throw new SchoolDataException("Address cannot be empty");
        }
        if (!isValidPhoneNumber(phoneNumber)) {
            throw new SchoolDataException("Invalid phone number format");
        }
        if (!isValidEmail(email)) {
            throw new SchoolDataException("Invalid email format");
        }

        this.schoolName = schoolName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public School() {
        super();
    }

    private boolean isValidPhoneNumber(String phone) {
        return phone != null && phone.matches("^[0-9]{10}$");
    }

    private boolean isValidEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }

    public String getSchoolName() { return schoolName; }

    public void setSchoolName(String schoolName) {
        while (schoolName == null || schoolName.trim().isEmpty()) {
            System.out.print("School name cannot be empty. Please enter school name again: ");
            schoolName = sc.nextLine();
        }
        this.schoolName = schoolName;
    }

    public String getAddress() { return address; }

    public void setAddress(String address) {
        while (address == null || address.trim().isEmpty()) {
            System.out.print("Address cannot be empty. Please enter address again: ");
            address = sc.nextLine();
        }
        this.address = address;
    }

    public String getPhoneNumber() { return phoneNumber; }

    public void setPhoneNumber(String phoneNumber) {
        while (!isValidPhoneNumber(phoneNumber)) {
            System.out.print("Phone number must be 10 digits. Please enter phone number again: ");
            phoneNumber = sc.nextLine();
        }
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() { return email; }

    public void setEmail(String email) {
        while (!isValidEmail(email)) {
            System.out.print("Invalid email format. Please enter email again: ");
            email = sc.nextLine();
        }
        this.email = email;
    }
}