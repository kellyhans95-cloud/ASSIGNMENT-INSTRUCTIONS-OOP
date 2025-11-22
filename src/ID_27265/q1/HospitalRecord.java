package ID_27265.q1;

import ID_27265.q3.Entity;

import java.time.LocalDate;

public class HospitalRecord extends Bill {
    public HospitalRecord(int id, String createdDate, String updatedDate,
                          String hospitalName, String address, String phoneNumber, String email,
                          String departmentName, String departmentCode,
                          String doctorName, String specialization, String doctorEmail, String phone,
                          String nurseName, String shift, int yearsOfExperience,
                          String patientName, int age, String gender, String contactNumber,
                          LocalDate admissionDate, String roomNumber, double roomCharges,
                          String diagnosis, String treatmentGiven, double treatmentCost,
                          double doctorFee, double medicineCost) throws HospitalDataException {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email, departmentName, departmentCode, doctorName, specialization, doctorEmail, phone, nurseName, shift, yearsOfExperience, patientName, age, gender, contactNumber, admissionDate, roomNumber, roomCharges, diagnosis, treatmentGiven, treatmentCost, doctorFee, medicineCost);
    }

    public HospitalRecord() {
        super();
    }

    // Override generateBill method
    @Override
    public double generateBill() {
        return getRoomCharges() + getTreatmentCost() + getDoctorFee() + getMedicineCost();
    }

    // Display hospital record
    public void displayHospitalRecord() {
        System.out.println("\n=== HOSPITAL RECORD ===");
        System.out.println("Hospital: " + getHospitalName() + " - " + getAddress());
        System.out.println("Department: " + getDepartmentName() + " (" + getDepartmentCode() + ")");
        System.out.println("Doctor: " + getDoctorName() + " - " + getSpecialization());
        System.out.println("Nurse: " + getNurseName() + " (" + getShift() + " shift)");
        System.out.println("Patient: " + getPatientName() + " - Age: " + getAge() + ", Gender: " + getGender());
        System.out.println("Admission: " + getAdmissionDate() + " - Room: " + getRoomNumber());
        System.out.println("Diagnosis: " + getDiagnosis());
        System.out.println("Treatment: " + getTreatmentGiven());
        System.out.println("\nBILL BREAKDOWN:");
        System.out.println("  Room Charges: $" + getRoomCharges());
        System.out.println("  Treatment Cost: $" + getTreatmentCost());
        System.out.println("  Doctor Fee: $" + getDoctorFee());
        System.out.println("  Medicine Cost: $" + getMedicineCost());
        System.out.println("  TOTAL BILL: $" + generateBill());
        System.out.println("=======================");
        System.out.println("===           ID: "+new Entity().getId(27265)+"         ===");
    }
}