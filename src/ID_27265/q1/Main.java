package ID_27265.q1;

import ID_27265.q3.Entity;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws HospitalDataException {
        Scanner sc = new Scanner(System.in);

        HospitalRecord record = new HospitalRecord();

        System.out.println("== HOSPITAL MANAGEMENT SYSTEM ==");
        System.out.println("===  ID: "+new Entity().getId(27265)+"   ===");

        // Read Hospital data
        System.out.print("Enter Hospital Name: ");
        record.setHospitalName(sc.nextLine());

        System.out.print("Enter Address: ");
        record.setAddress(sc.nextLine());

        System.out.print("Enter Phone Number (10 digits): ");
        record.setPhoneNumber(sc.nextLine());

        System.out.print("Enter Email: ");
        record.setEmail(sc.nextLine());

        // Read Department data
        System.out.print("Enter Department Name: ");
        record.setDepartmentName(sc.nextLine());

        System.out.print("Enter Department Code (alphanumeric, min 3 chars): ");
        record.setDepartmentCode(sc.nextLine());

        // Read Doctor data
        System.out.print("Enter Doctor Name: ");
        record.setDoctorName(sc.nextLine());

        System.out.print("Enter Specialization: ");
        record.setSpecialization(sc.nextLine());

        System.out.print("Enter Doctor Email: ");
        record.setDoctorEmail(sc.nextLine());

        System.out.print("Enter Doctor Phone (10 digits): ");
        record.setPhone(sc.nextLine());

        // Read Nurse data
        System.out.print("Enter Nurse Name: ");
        record.setNurseName(sc.nextLine());

        System.out.print("Enter Shift (Day/Night): ");
        record.setShift(sc.nextLine());

        System.out.print("Enter Years of Experience: ");
        record.setYearsOfExperience(sc.nextInt());
        sc.nextLine();

        // Read Patient data
        System.out.print("Enter Patient Name: ");
        record.setPatientName(sc.nextLine());

        System.out.print("Enter Age: ");
        record.setAge(sc.nextInt());
        sc.nextLine();

        System.out.print("Enter Gender (Male/Female/Other): ");
        record.setGender(sc.nextLine());

        System.out.print("Enter Contact Number: ");
        record.setContactNumber(sc.nextLine());

        // Read Admission data
        System.out.print("Enter Admission Date (YYYY-MM-DD): ");
        record.setAdmissionDate(java.time.LocalDate.parse(sc.nextLine()));

        System.out.print("Enter Room Number: ");
        record.setRoomNumber(sc.nextLine());

        System.out.print("Enter Room Charges: ");
        record.setRoomCharges(sc.nextDouble());
        sc.nextLine();

        // Read Treatment data
        System.out.print("Enter Diagnosis: ");
        record.setDiagnosis(sc.nextLine());

        System.out.print("Enter Treatment Given: ");
        record.setTreatmentGiven(sc.nextLine());

        System.out.print("Enter Treatment Cost: ");
        record.setTreatmentCost(sc.nextDouble());
        sc.nextLine();

        // Read Bill data
        System.out.print("Enter Doctor Fee: ");
        record.setDoctorFee(sc.nextDouble());
        sc.nextLine();

        System.out.print("Enter Medicine Cost: ");
        record.setMedicineCost(sc.nextDouble());
        sc.nextLine();

        // Display hospital record
        System.out.println("\n" + "=".repeat(40));
        record.displayHospitalRecord();

        sc.close();
    }
}