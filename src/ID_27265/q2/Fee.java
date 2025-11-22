package ID_27265.q2;

import java.time.LocalDate;
import java.util.Scanner;

public class Fee extends Result {
    private double tuitionFee;
    private double examFee;
    private double totalFee;
    Scanner sc=new Scanner(System.in);

    public Fee(int id, String createdDate, String updatedDate,
               String schoolName, String address, String phoneNumber, String email,
               String departmentName, String departmentCode,
               String teacherName, String subject, String teacherEmail, String phone,
               String studentName, int rollNumber, String grade, String contactNumber,
               String courseName, String courseCode, int creditHours,
               String examName, double maxMarks, LocalDate examDate,
               double obtainedMarks, String remarks,
               double tuitionFee, double examFee) throws SchoolDataException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email, departmentName, departmentCode, teacherName, subject, teacherEmail, phone, studentName, rollNumber, grade, contactNumber, courseName, courseCode, creditHours, examName, maxMarks, examDate, obtainedMarks, remarks);
        this.sc = new Scanner(System.in);

        if (tuitionFee <= 0) {
            throw new SchoolDataException("Tuition fee must be greater than 0");
        }
        if (examFee <= 0) {
            throw new SchoolDataException("Exam fee must be greater than 0");
        }

        this.tuitionFee = tuitionFee;
        this.examFee = examFee;
        this.totalFee = tuitionFee + examFee;
    }

    public Fee() {
        super();
    }

    public double getTuitionFee() { return tuitionFee; }

    public void setTuitionFee(double tuitionFee) {
        while (true) {
            try {
                if (tuitionFee <= 0) {
                    System.out.print("Tuition fee must be greater than 0. Please enter tuition fee again: ");
                    tuitionFee = Double.parseDouble(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for tuition fee: ");
            }
        }
        this.tuitionFee = tuitionFee;
        this.totalFee = this.tuitionFee + this.examFee;
    }

    public double getExamFee() { return examFee; }

    public void setExamFee(double examFee) {
        while (true) {
            try {
                if (examFee <= 0) {
                    System.out.print("Exam fee must be greater than 0. Please enter exam fee again: ");
                    examFee = Double.parseDouble(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for exam fee: ");
            }
        }
        this.examFee = examFee;
        this.totalFee = this.tuitionFee + this.examFee;
    }

    public double getTotalFee() { return totalFee; }
}