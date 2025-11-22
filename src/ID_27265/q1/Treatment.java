package ID_27265.q1;

import java.time.LocalDate;
import java.util.Scanner;

public class Treatment extends Admission {
    private String diagnosis;
    private String treatmentGiven;
    private double treatmentCost;
    Scanner sc=new Scanner(System.in);

    public Treatment(int id, String createdDate, String updatedDate,
                     String hospitalName, String address, String phoneNumber, String email,
                     String departmentName, String departmentCode,
                     String doctorName, String specialization, String doctorEmail, String phone,
                     String nurseName, String shift, int yearsOfExperience,
                     String patientName, int age, String gender, String contactNumber,
                     LocalDate admissionDate, String roomNumber, double roomCharges,
                     String diagnosis, String treatmentGiven, double treatmentCost) throws HospitalDataException {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email, departmentName, departmentCode, doctorName, specialization, doctorEmail, phone, nurseName, shift, yearsOfExperience, patientName, age, gender, contactNumber, admissionDate, roomNumber, roomCharges);
        this.sc = new Scanner(System.in);

        if (diagnosis == null || diagnosis.trim().isEmpty()) {
            throw new HospitalDataException("Diagnosis cannot be empty");
        }
        if (treatmentGiven == null || treatmentGiven.trim().isEmpty()) {
            throw new HospitalDataException("Treatment given cannot be empty");
        }
        if (treatmentCost <= 0) {
            throw new HospitalDataException("Treatment cost must be greater than 0");
        }

        this.diagnosis = diagnosis;
        this.treatmentGiven = treatmentGiven;
        this.treatmentCost = treatmentCost;
    }

    public Treatment() {
        super();
    }

    public String getDiagnosis() { return diagnosis; }

    public void setDiagnosis(String diagnosis) {
        while (diagnosis == null || diagnosis.trim().isEmpty()) {
            System.out.print("Diagnosis cannot be empty. Please enter diagnosis again: ");
            diagnosis = sc.nextLine();
        }
        this.diagnosis = diagnosis;
    }

    public String getTreatmentGiven() { return treatmentGiven; }

    public void setTreatmentGiven(String treatmentGiven) {
        while (treatmentGiven == null || treatmentGiven.trim().isEmpty()) {
            System.out.print("Treatment given cannot be empty. Please enter treatment given again: ");
            treatmentGiven = sc.nextLine();
        }
        this.treatmentGiven = treatmentGiven;
    }

    public double getTreatmentCost() { return treatmentCost; }

    public void setTreatmentCost(double treatmentCost) {
        while (true) {
            try {
                if (treatmentCost <= 0) {
                    System.out.print("Treatment cost must be greater than 0. Please enter treatment cost again: ");
                    treatmentCost = Double.parseDouble(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for treatment cost: ");
            }
        }
        this.treatmentCost = treatmentCost;
    }
}