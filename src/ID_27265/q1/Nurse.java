package ID_27265.q1;

import java.util.Scanner;

public class Nurse extends Doctor {
    private String nurseName;
    private String shift;
    private int yearsOfExperience;
    Scanner sc=new Scanner(System.in);

    public Nurse(int id, String createdDate, String updatedDate,
                 String hospitalName, String address, String phoneNumber, String email,
                 String departmentName, String departmentCode,
                 String doctorName, String specialization, String doctorEmail, String phone,
                 String nurseName, String shift, int yearsOfExperience) throws HospitalDataException {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email, departmentName, departmentCode, doctorName, specialization, doctorEmail, phone);
        this.sc = new Scanner(System.in);

        if (nurseName == null || nurseName.trim().isEmpty()) {
            throw new HospitalDataException("Nurse name cannot be empty");
        }
        if (!isValidShift(shift)) {
            throw new HospitalDataException("Shift must be 'Day' or 'Night'");
        }
        if (yearsOfExperience < 0) {
            throw new HospitalDataException("Years of experience cannot be negative");
        }

        this.nurseName = nurseName;
        this.shift = shift;
        this.yearsOfExperience = yearsOfExperience;
    }

    public Nurse() {
        super();
    }

    private boolean isValidShift(String shift) {
        return shift != null && (shift.equalsIgnoreCase("Day") || shift.equalsIgnoreCase("Night"));
    }

    public String getNurseName() { return nurseName; }

    public void setNurseName(String nurseName) {
        while (nurseName == null || nurseName.trim().isEmpty()) {
            System.out.print("Nurse name cannot be empty. Please enter nurse name again: ");
            nurseName = sc.nextLine();
        }
        this.nurseName = nurseName;
    }

    public String getShift() { return shift; }

    public void setShift(String shift) {
        while (!isValidShift(shift)) {
            System.out.print("Shift must be 'Day' or 'Night'. Please enter shift again: ");
            shift = sc.nextLine();
        }
        this.shift = shift;
    }

    public int getYearsOfExperience() { return yearsOfExperience; }

    public void setYearsOfExperience(int yearsOfExperience) {
        while (true) {
            try {
                if (yearsOfExperience < 0) {
                    System.out.print("Years of experience cannot be negative. Please enter years again: ");
                    yearsOfExperience = Integer.parseInt(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for years of experience: ");
            }
        }
        this.yearsOfExperience = yearsOfExperience;
    }
}