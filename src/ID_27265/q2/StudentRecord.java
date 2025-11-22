package ID_27265.q2;

import ID_27265.q3.Entity;

import java.time.LocalDate;

public class StudentRecord extends Fee {
    private double averageMarks;

    public StudentRecord(int id, String createdDate, String updatedDate,
                         String schoolName, String address, String phoneNumber, String email,
                         String departmentName, String departmentCode,
                         String teacherName, String subject, String teacherEmail, String phone,
                         String studentName, int rollNumber, String grade, String contactNumber,
                         String courseName, String courseCode, int creditHours,
                         String examName, double maxMarks, LocalDate examDate,
                         double obtainedMarks, String remarks,
                         double tuitionFee, double examFee) throws SchoolDataException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email, departmentName, departmentCode, teacherName, subject, teacherEmail, phone, studentName, rollNumber, grade, contactNumber, courseName, courseCode, creditHours, examName, maxMarks, examDate, obtainedMarks, remarks, tuitionFee, examFee);
        this.averageMarks = calculateAverageMarks();
    }

    public StudentRecord() {
        super();
    }

    public double calculateAverageMarks() {
        return (getObtainedMarks() / getMaxMarks()) * 100;
    }

    public double getAverageMarks() { return averageMarks; }

    // Update average marks when obtained marks or max marks change
    public void updateAverageMarks() {
        this.averageMarks = calculateAverageMarks();
    }

    // Display student record
    public void displayStudentRecord() {
        System.out.println("\n=== STUDENT RECORD ===");
        System.out.println("School: " + getSchoolName() + " - " + getAddress());
        System.out.println("Department: " + getDepartmentName() + " (" + getDepartmentCode() + ")");
        System.out.println("Teacher: " + getTeacherName() + " - " + getSubject());
        System.out.println("Student: " + getStudentName() + " (Roll: " + getRollNumber() + ")");
        System.out.println("Grade: " + getGrade() + " | Contact: " + getContactNumber());
        System.out.println("Course: " + getCourseName() + " (" + getCourseCode() + ")");
        System.out.println("Credit Hours: " + getCreditHours());
        System.out.println("Exam: " + getExamName() + " on " + getExamDate());
        System.out.println("Marks: " + getObtainedMarks() + "/" + getMaxMarks());
        System.out.println("Average: " + String.format("%.2f", calculateAverageMarks()) + "%");
        System.out.println("Remarks: " + getRemarks());
        System.out.println("Fees - Tuition: $" + getTuitionFee() + ", Exam: $" + getExamFee() + ", Total: $" + getTotalFee());
        System.out.println("======================");
        System.out.println("===           ID: "+new Entity().getId(27265)+"         ===");
    }
}