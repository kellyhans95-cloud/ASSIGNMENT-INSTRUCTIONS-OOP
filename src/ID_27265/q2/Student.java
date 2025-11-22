package ID_27265.q2;

import java.util.Scanner;

public class Student extends Teacher {
    private String studentName;
    private int rollNumber;
    private String grade;
    private String contactNumber;
    Scanner sc=new Scanner(System.in);

    public Student(int id, String createdDate, String updatedDate,
                   String schoolName, String address, String phoneNumber, String email,
                   String departmentName, String departmentCode,
                   String teacherName, String subject, String teacherEmail, String phone,
                   String studentName, int rollNumber, String grade, String contactNumber) throws SchoolDataException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email, departmentName, departmentCode, teacherName, subject, teacherEmail, phone);
        this.sc = new Scanner(System.in);

        if (studentName == null || studentName.trim().isEmpty()) {
            throw new SchoolDataException("Student name cannot be empty");
        }
        if (rollNumber <= 0) {
            throw new SchoolDataException("Roll number must be greater than 0");
        }
        if (grade == null || grade.trim().isEmpty()) {
            throw new SchoolDataException("Grade cannot be empty");
        }
        if (contactNumber == null || contactNumber.trim().isEmpty()) {
            throw new SchoolDataException("Contact number cannot be empty");
        }

        this.studentName = studentName;
        this.rollNumber = rollNumber;
        this.grade = grade;
        this.contactNumber = contactNumber;
    }

    public Student() {
        super();
    }

    public String getStudentName() { return studentName; }

    public void setStudentName(String studentName) {
        while (studentName == null || studentName.trim().isEmpty()) {
            System.out.print("Student name cannot be empty. Please enter student name again: ");
            studentName = sc.nextLine();
        }
        this.studentName = studentName;
    }

    public int getRollNumber() { return rollNumber; }

    public void setRollNumber(int rollNumber) {
        while (true) {
            try {
                if (rollNumber <= 0) {
                    System.out.print("Roll number must be greater than 0. Please enter roll number again: ");
                    rollNumber = Integer.parseInt(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for roll number: ");
            }
        }
        this.rollNumber = rollNumber;
    }

    public String getGrade() { return grade; }

    public void setGrade(String grade) {
        while (grade == null || grade.trim().isEmpty()) {
            System.out.print("Grade cannot be empty. Please enter grade again: ");
            grade = sc.nextLine();
        }
        this.grade = grade;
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