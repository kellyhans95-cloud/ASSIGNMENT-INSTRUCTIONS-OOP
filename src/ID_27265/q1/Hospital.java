package ID_27265.q1;

import java.util.Scanner;

public class Hospital extends Entity {
    private String hospitalName;
    private String address;
    private String phoneNumber;
    private String email;
    Scanner sc=new Scanner(System.in);

    public Hospital(int id, String createdDate, String updatedDate,
                    String hospitalName, String address, String phoneNumber, String email) throws HospitalDataException {
        super(id, java.time.LocalDate.parse(createdDate), java.time.LocalDate.parse(updatedDate));
        this.sc = new Scanner(System.in);

        if (hospitalName == null || hospitalName.trim().isEmpty()) {
            throw new HospitalDataException("Hospital name cannot be empty");
        }
        if (address == null || address.trim().isEmpty()) {
            throw new HospitalDataException("Address cannot be empty");
        }
        if (!isValidPhoneNumber(phoneNumber)) {
            throw new HospitalDataException("Phone number must be 10 digits");
        }
        if (!isValidEmail(email)) {
            throw new HospitalDataException("Invalid email format");
        }

        this.hospitalName = hospitalName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public Hospital() {
        super();
    }

    private boolean isValidPhoneNumber(String phone) {
        return phone != null && phone.matches("^[0-9]{10}$");
    }

    private boolean isValidEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }

    public String getHospitalName() { return hospitalName; }

    public void setHospitalName(String hospitalName) {
        while (hospitalName == null || hospitalName.trim().isEmpty()) {
            System.out.print("Hospital name cannot be empty. Please enter hospital name again: ");
            hospitalName = sc.nextLine();
        }
        this.hospitalName = hospitalName;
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