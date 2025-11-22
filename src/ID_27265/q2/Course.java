package ID_27265.q2;

import java.util.Scanner;

public class Course extends Student {
    private String courseName;
    private String courseCode;
    private int creditHours;
    Scanner sc=new Scanner(System.in);

    public Course(int id, String createdDate, String updatedDate,
                  String schoolName, String address, String phoneNumber, String email,
                  String departmentName, String departmentCode,
                  String teacherName, String subject, String teacherEmail, String phone,
                  String studentName, int rollNumber, String grade, String contactNumber,
                  String courseName, String courseCode, int creditHours) throws SchoolDataException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email, departmentName, departmentCode, teacherName, subject, teacherEmail, phone, studentName, rollNumber, grade, contactNumber);
        this.sc = new Scanner(System.in);

        if (courseName == null || courseName.trim().isEmpty()) {
            throw new SchoolDataException("Course name cannot be empty");
        }
        if (courseCode == null || courseCode.trim().isEmpty()) {
            throw new SchoolDataException("Course code cannot be empty");
        }
        if (creditHours <= 0) {
            throw new SchoolDataException("Credit hours must be greater than 0");
        }

        this.courseName = courseName;
        this.courseCode = courseCode;
        this.creditHours = creditHours;
    }

    public Course() {
        super();
    }

    public String getCourseName() { return courseName; }

    public void setCourseName(String courseName) {
        while (courseName == null || courseName.trim().isEmpty()) {
            System.out.print("Course name cannot be empty. Please enter course name again: ");
            courseName = sc.nextLine();
        }
        this.courseName = courseName;
    }

    public String getCourseCode() { return courseCode; }

    public void setCourseCode(String courseCode) {
        while (courseCode == null || courseCode.trim().isEmpty()) {
            System.out.print("Course code cannot be empty. Please enter course code again: ");
            courseCode = sc.nextLine();
        }
        this.courseCode = courseCode;
    }

    public int getCreditHours() { return creditHours; }

    public void setCreditHours(int creditHours) {
        while (true) {
            try {
                if (creditHours <= 0) {
                    System.out.print("Credit hours must be greater than 0. Please enter credit hours again: ");
                    creditHours = Integer.parseInt(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for credit hours: ");
            }
        }
        this.creditHours = creditHours;
    }
}