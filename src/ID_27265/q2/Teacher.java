package ID_27265.q2;

import java.util.Scanner;

public class Teacher extends Department {
    private String teacherName;
    private String subject;
    private String teacherEmail;
    private String phone;
    Scanner sc=new Scanner(System.in);

    public Teacher(int id, String createdDate, String updatedDate,
                   String schoolName, String address, String phoneNumber, String email,
                   String departmentName, String departmentCode,
                   String teacherName, String subject, String teacherEmail, String phone) throws SchoolDataException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email, departmentName, departmentCode);
        this.sc = new Scanner(System.in);

        if (teacherName == null || teacherName.trim().isEmpty()) {
            throw new SchoolDataException("Teacher name cannot be empty");
        }
        if (subject == null || subject.trim().isEmpty()) {
            throw new SchoolDataException("Subject cannot be empty");
        }
        if (!isValidEmail(teacherEmail)) {
            throw new SchoolDataException("Invalid teacher email format");
        }
        if (!isValidPhoneNumber(phone)) {
            throw new SchoolDataException("Invalid phone number format");
        }

        this.teacherName = teacherName;
        this.subject = subject;
        this.teacherEmail = teacherEmail;
        this.phone = phone;
    }

    public Teacher() {
        super();
    }

    private boolean isValidEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }

    private boolean isValidPhoneNumber(String phone) {
        return phone != null && phone.matches("^[0-9]{10}$");
    }

    public String getTeacherName() { return teacherName; }

    public void setTeacherName(String teacherName) {
        while (teacherName == null || teacherName.trim().isEmpty()) {
            System.out.print("Teacher name cannot be empty. Please enter teacher name again: ");
            teacherName = sc.nextLine();
        }
        this.teacherName = teacherName;
    }

    public String getSubject() { return subject; }

    public void setSubject(String subject) {
        while (subject == null || subject.trim().isEmpty()) {
            System.out.print("Subject cannot be empty. Please enter subject again: ");
            subject = sc.nextLine();
        }
        this.subject = subject;
    }

    public String getTeacherEmail() { return teacherEmail; }

    public void setTeacherEmail(String teacherEmail) {
        while (!isValidEmail(teacherEmail)) {
            System.out.print("Invalid teacher email format. Please enter teacher email again: ");
            teacherEmail = sc.nextLine();
        }
        this.teacherEmail = teacherEmail;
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