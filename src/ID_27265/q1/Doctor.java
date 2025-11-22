package ID_27265.q1;

import java.util.Scanner;

public class Doctor extends Department {
    private String doctorName;
    private String specialization;
    private String doctorEmail;
    private String phone;
    Scanner sc=new Scanner(System.in);

    public Doctor(int id, String createdDate, String updatedDate,
                  String hospitalName, String address, String phoneNumber, String email,
                  String departmentName, String departmentCode,
                  String doctorName, String specialization, String doctorEmail, String phone) throws HospitalDataException {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email, departmentName, departmentCode);
        this.sc = new Scanner(System.in);

        if (doctorName == null || doctorName.trim().isEmpty()) {
            throw new HospitalDataException("Doctor name cannot be empty");
        }
        if (specialization == null || specialization.trim().isEmpty()) {
            throw new HospitalDataException("Specialization cannot be empty");
        }
        if (!isValidEmail(doctorEmail)) {
            throw new HospitalDataException("Invalid doctor email format");
        }
        if (!isValidPhoneNumber(phone)) {
            throw new HospitalDataException("Invalid phone number format");
        }

        this.doctorName = doctorName;
        this.specialization = specialization;
        this.doctorEmail = doctorEmail;
        this.phone = phone;
    }

    public Doctor() {
        super();
    }

    private boolean isValidEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }

    private boolean isValidPhoneNumber(String phone) {
        return phone != null && phone.matches("^[0-9]{10}$");
    }

    public String getDoctorName() { return doctorName; }

    public void setDoctorName(String doctorName) {
        while (doctorName == null || doctorName.trim().isEmpty()) {
            System.out.print("Doctor name cannot be empty. Please enter doctor name again: ");
            doctorName = sc.nextLine();
        }
        this.doctorName = doctorName;
    }

    public String getSpecialization() { return specialization; }

    public void setSpecialization(String specialization) {
        while (specialization == null || specialization.trim().isEmpty()) {
            System.out.print("Specialization cannot be empty. Please enter specialization again: ");
            specialization = sc.nextLine();
        }
        this.specialization = specialization;
    }

    public String getDoctorEmail() { return doctorEmail; }

    public void setDoctorEmail(String doctorEmail) {
        while (!isValidEmail(doctorEmail)) {
            System.out.print("Invalid doctor email format. Please enter doctor email again: ");
            doctorEmail = sc.nextLine();
        }
        this.doctorEmail = doctorEmail;
    }

    public String getPhone() { return phone; }

    public void setPhone(String phone) {
        while (!isValidPhoneNumber(phone)) {
            System.out.print("Phone number must be 10 digits. Please enter phone number again: ");
            phone = sc.nextLine();
        }
        this.phone = phone;
    }
}