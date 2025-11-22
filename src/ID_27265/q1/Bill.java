package ID_27265.q1;

import java.time.LocalDate;
import java.util.Scanner;

public class Bill extends Treatment {
    private double doctorFee;
    private double medicineCost;
    private double totalBill;
    Scanner sc=new Scanner(System.in);

    public Bill(int id, String createdDate, String updatedDate,
                String hospitalName, String address, String phoneNumber, String email,
                String departmentName, String departmentCode,
                String doctorName, String specialization, String doctorEmail, String phone,
                String nurseName, String shift, int yearsOfExperience,
                String patientName, int age, String gender, String contactNumber,
                LocalDate admissionDate, String roomNumber, double roomCharges,
                String diagnosis, String treatmentGiven, double treatmentCost,
                double doctorFee, double medicineCost) throws HospitalDataException {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email, departmentName, departmentCode, doctorName, specialization, doctorEmail, phone, nurseName, shift, yearsOfExperience, patientName, age, gender, contactNumber, admissionDate, roomNumber, roomCharges, diagnosis, treatmentGiven, treatmentCost);
        this.sc = new Scanner(System.in);

        if (doctorFee <= 0) {
            throw new HospitalDataException("Doctor fee must be greater than 0");
        }
        if (medicineCost <= 0) {
            throw new HospitalDataException("Medicine cost must be greater than 0");
        }

        this.doctorFee = doctorFee;
        this.medicineCost = medicineCost;
        this.totalBill = generateBill();

        if (totalBill <= 0) {
            throw new HospitalDataException("Total bill must be greater than 0");
        }
    }

    public Bill() {
        super();
    }

    public double generateBill() {
        return getRoomCharges() + getTreatmentCost() + doctorFee + medicineCost;
    }

    public double getDoctorFee() { return doctorFee; }

    public void setDoctorFee(double doctorFee) {
        while (true) {
            try {
                if (doctorFee <= 0) {
                    System.out.print("Doctor fee must be greater than 0. Please enter doctor fee again: ");
                    doctorFee = Double.parseDouble(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for doctor fee: ");
            }
        }
        this.doctorFee = doctorFee;
        this.totalBill = generateBill();
    }

    public double getMedicineCost() { return medicineCost; }

    public void setMedicineCost(double medicineCost) {
        while (true) {
            try {
                if (medicineCost <= 0) {
                    System.out.print("Medicine cost must be greater than 0. Please enter medicine cost again: ");
                    medicineCost = Double.parseDouble(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for medicine cost: ");
            }
        }
        this.medicineCost = medicineCost;
        this.totalBill = generateBill();
    }

    public double getTotalBill() { return totalBill; }
}