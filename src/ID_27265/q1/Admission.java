package ID_27265.q1;

import java.time.LocalDate;
import java.util.Scanner;

public class Admission extends Patient {
    private LocalDate admissionDate;
    private String roomNumber;
    private double roomCharges;
    Scanner sc=new Scanner(System.in);

    public Admission(int id, String createdDate, String updatedDate,
                     String hospitalName, String address, String phoneNumber, String email,
                     String departmentName, String departmentCode,
                     String doctorName, String specialization, String doctorEmail, String phone,
                     String nurseName, String shift, int yearsOfExperience,
                     String patientName, int age, String gender, String contactNumber,
                     LocalDate admissionDate, String roomNumber, double roomCharges) throws HospitalDataException {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email, departmentName, departmentCode, doctorName, specialization, doctorEmail, phone, nurseName, shift, yearsOfExperience, patientName, age, gender, contactNumber);
        this.sc = new Scanner(System.in);

        if (admissionDate == null) {
            throw new HospitalDataException("Admission date cannot be null");
        }
        if (roomNumber == null || roomNumber.trim().isEmpty()) {
            throw new HospitalDataException("Room number cannot be empty");
        }
        if (roomCharges <= 0) {
            throw new HospitalDataException("Room charges must be greater than 0");
        }

        this.admissionDate = admissionDate;
        this.roomNumber = roomNumber;
        this.roomCharges = roomCharges;
    }

    public Admission() {
        super();
    }

    public LocalDate getAdmissionDate() { return admissionDate; }

    public void setAdmissionDate(LocalDate admissionDate) {
        while (admissionDate == null) {
            System.out.print("Admission date cannot be null. Please enter admission date (YYYY-MM-DD): ");
            String input = sc.nextLine();
            try {
                admissionDate = LocalDate.parse(input);
            } catch (Exception e) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            }
        }
        this.admissionDate = admissionDate;
    }

    public String getRoomNumber() { return roomNumber; }

    public void setRoomNumber(String roomNumber) {
        while (roomNumber == null || roomNumber.trim().isEmpty()) {
            System.out.print("Room number cannot be empty. Please enter room number again: ");
            roomNumber = sc.nextLine();
        }
        this.roomNumber = roomNumber;
    }

    public double getRoomCharges() { return roomCharges; }

    public void setRoomCharges(double roomCharges) {
        while (true) {
            try {
                if (roomCharges <= 0) {
                    System.out.print("Room charges must be greater than 0. Please enter room charges again: ");
                    roomCharges = Double.parseDouble(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for room charges: ");
            }
        }
        this.roomCharges = roomCharges;
    }
}