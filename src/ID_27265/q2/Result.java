package ID_27265.q2;

import java.time.LocalDate;
import java.util.Scanner;

public class Result extends Exam {
    private double obtainedMarks;
    private String remarks;
    Scanner sc=new Scanner(System.in);

    public Result(int id, String createdDate, String updatedDate,
                  String schoolName, String address, String phoneNumber, String email,
                  String departmentName, String departmentCode,
                  String teacherName, String subject, String teacherEmail, String phone,
                  String studentName, int rollNumber, String grade, String contactNumber,
                  String courseName, String courseCode, int creditHours,
                  String examName, double maxMarks, LocalDate examDate,
                  double obtainedMarks, String remarks) throws SchoolDataException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email, departmentName, departmentCode, teacherName, subject, teacherEmail, phone, studentName, rollNumber, grade, contactNumber, courseName, courseCode, creditHours, examName, maxMarks, examDate);
        this.sc = new Scanner(System.in);

        if (obtainedMarks < 0) {
            throw new SchoolDataException("Obtained marks cannot be negative");
        }
        if (remarks == null || remarks.trim().isEmpty()) {
            throw new SchoolDataException("Remarks cannot be empty");
        }

        this.obtainedMarks = obtainedMarks;
        this.remarks = remarks;
    }

    public Result() {
        super();
    }

    public double getObtainedMarks() { return obtainedMarks; }

    public void setObtainedMarks(double obtainedMarks) {
        while (true) {
            try {
                if (obtainedMarks < 0) {
                    System.out.print("Obtained marks cannot be negative. Please enter obtained marks again: ");
                    obtainedMarks = Double.parseDouble(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for obtained marks: ");
            }
        }
        this.obtainedMarks = obtainedMarks;
    }

    public String getRemarks() { return remarks; }

    public void setRemarks(String remarks) {
        while (remarks == null || remarks.trim().isEmpty()) {
            System.out.print("Remarks cannot be empty. Please enter remarks again: ");
            remarks = sc.nextLine();
        }
        this.remarks = remarks;
    }
}