package ID_27265.q2;

import java.time.LocalDate;
import java.util.Scanner;

public class Exam extends Course {
    private String examName;
    private double maxMarks;
    private LocalDate examDate;
    Scanner sc=new Scanner(System.in);

    public Exam(int id, String createdDate, String updatedDate,
                String schoolName, String address, String phoneNumber, String email,
                String departmentName, String departmentCode,
                String teacherName, String subject, String teacherEmail, String phone,
                String studentName, int rollNumber, String grade, String contactNumber,
                String courseName, String courseCode, int creditHours,
                String examName, double maxMarks, LocalDate examDate) throws SchoolDataException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email, departmentName, departmentCode, teacherName, subject, teacherEmail, phone, studentName, rollNumber, grade, contactNumber, courseName, courseCode, creditHours);
        this.sc = new Scanner(System.in);

        if (examName == null || examName.trim().isEmpty()) {
            throw new SchoolDataException("Exam name cannot be empty");
        }
        if (maxMarks <= 0) {
            throw new SchoolDataException("Maximum marks must be greater than 0");
        }
        if (examDate == null) {
            throw new SchoolDataException("Exam date cannot be null");
        }

        this.examName = examName;
        this.maxMarks = maxMarks;
        this.examDate = examDate;
    }

    public Exam() {
        super();
    }

    public String getExamName() { return examName; }

    public void setExamName(String examName) {
        while (examName == null || examName.trim().isEmpty()) {
            System.out.print("Exam name cannot be empty. Please enter exam name again: ");
            examName = sc.nextLine();
        }
        this.examName = examName;
    }

    public double getMaxMarks() { return maxMarks; }

    public void setMaxMarks(double maxMarks) {
        while (true) {
            try {
                if (maxMarks <= 0) {
                    System.out.print("Maximum marks must be greater than 0. Please enter maximum marks again: ");
                    maxMarks = Double.parseDouble(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for maximum marks: ");
            }
        }
        this.maxMarks = maxMarks;
    }

    public LocalDate getExamDate() { return examDate; }

    public void setExamDate(LocalDate examDate) {
        while (examDate == null) {
            System.out.print("Exam date cannot be null. Please enter exam date (YYYY-MM-DD): ");
            String input = sc.nextLine();
            try {
                examDate = LocalDate.parse(input);
            } catch (Exception e) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            }
        }
        this.examDate = examDate;
    }
}