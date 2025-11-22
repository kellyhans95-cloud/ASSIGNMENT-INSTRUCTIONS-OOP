package ID_27265.q1;

import java.util.Scanner;

public class Patient extends Nurse {
    private String patientName;
    private int age;
    private String gender;
    private String contactNumber;
    Scanner sc=new Scanner(System.in);

    public Patient(int id, String createdDate, String updatedDate,
                   String hospitalName, String address, String phoneNumber, String email,
                   String departmentName, String departmentCode,
                   String doctorName, String specialization, String doctorEmail, String phone,
                   String nurseName, String shift, int yearsOfExperience,
                   String patientName, int age, String gender, String contactNumber) throws HospitalDataException {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email, departmentName, departmentCode, doctorName, specialization, doctorEmail, phone, nurseName, shift, yearsOfExperience);
        this.sc = new Scanner(System.in);

        if (patientName == null || patientName.trim().isEmpty()) {
            throw new HospitalDataException("Patient name cannot be empty");
        }
        if (age <= 0) {
            throw new HospitalDataException("Age must be greater than 0");
        }
        if (!isValidGender(gender)) {
            throw new HospitalDataException("Gender must be 'Male', 'Female', or 'Other'");
        }
        if (contactNumber == null || contactNumber.trim().isEmpty()) {
            throw new HospitalDataException("Contact number cannot be empty");
        }

        this.patientName = patientName;
        this.age = age;
        this.gender = gender;
        this.contactNumber = contactNumber;
    }

    public Patient() {
        super();
    }

    private boolean isValidGender(String gender) {
        return gender != null && (gender.equalsIgnoreCase("Male") || gender.equalsIgnoreCase("Female") || gender.equalsIgnoreCase("Other"));
    }

    public String getPatientName() { return patientName; }

    public void setPatientName(String patientName) {
        while (patientName == null || patientName.trim().isEmpty()) {
            System.out.print("Patient name cannot be empty. Please enter patient name again: ");
            patientName = sc.nextLine();
        }
        this.patientName = patientName;
    }

    public int getAge() { return age; }

    public void setAge(int age) {
        while (true) {
            try {
                if (age <= 0) {
                    System.out.print("Age must be greater than 0. Please enter age again: ");
                    age = Integer.parseInt(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for age: ");
            }
        }
        this.age = age;
    }

    public String getGender() { return gender; }

    public void setGender(String gender) {
        while (!isValidGender(gender)) {
            System.out.print("Gender must be 'Male', 'Female', or 'Other'. Please enter gender again: ");
            gender = sc.nextLine();
        }
        this.gender = gender;
    }

    public String getContactNumber() { return contactNumber; }

    public void setContactNumber(String contactNumber) {
        while (contactNumber == null || contactNumber.trim().isEmpty()) {
            System.out.print("Contact number cannot be empty. Please enter contact number again: ");
            contactNumber = sc.nextLine();
        }
        this.contactNumber = contactNumber;
    }
}