package ID_27265.q2;

import ID_27265.q3.Entity;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        StudentRecord record = new StudentRecord();


        System.out.println("== SCHOOL MANAGEMENT SYSTEM ==");
        System.out.println("===           ID: "+new Entity().getId(27265)+"         ===");

        // Read School data
        System.out.print("Enter School Name: ");
        record.setSchoolName(sc.nextLine());

        System.out.print("Enter School Address: ");
        record.setAddress(sc.nextLine());

        System.out.print("Enter School Phone (10 digits): ");
        record.setPhoneNumber(sc.nextLine());

        System.out.print("Enter School Email: ");
        record.setEmail(sc.nextLine());

        // Read Department data
        System.out.print("Enter Department Name: ");
        record.setDepartmentName(sc.nextLine());

        System.out.print("Enter Department Code (min 3 alphanumeric chars): ");
        record.setDepartmentCode(sc.nextLine());

        // Read Teacher data
        System.out.print("Enter Teacher Name: ");
        record.setTeacherName(sc.nextLine());

        System.out.print("Enter Subject: ");
        record.setSubject(sc.nextLine());

        System.out.print("Enter Teacher Email: ");
        record.setTeacherEmail(sc.nextLine());

        System.out.print("Enter Teacher Phone (10 digits): ");
        record.setPhone(sc.nextLine());

        // Read Student data
        System.out.print("Enter Student Name: ");
        record.setStudentName(sc.nextLine());

        System.out.print("Enter Roll Number: ");
        record.setRollNumber(sc.nextInt());
        sc.nextLine();

        System.out.print("Enter Grade: ");
        record.setGrade(sc.nextLine());

        System.out.print("Enter Contact Number: ");
        record.setContactNumber(sc.nextLine());

        // Read Course data
        System.out.print("Enter Course Name: ");
        record.setCourseName(sc.nextLine());

        System.out.print("Enter Course Code: ");
        record.setCourseCode(sc.nextLine());

        System.out.print("Enter Credit Hours: ");
        record.setCreditHours(sc.nextInt());
        sc.nextLine();

        // Read Exam data
        System.out.print("Enter Exam Name: ");
        record.setExamName(sc.nextLine());

        System.out.print("Enter Maximum Marks: ");
        record.setMaxMarks(sc.nextDouble());
        sc.nextLine();

        System.out.print("Enter Exam Date (YYYY-MM-DD): ");
        record.setExamDate(java.time.LocalDate.parse(sc.nextLine()));

        // Read Result data
        System.out.print("Enter Obtained Marks: ");
        record.setObtainedMarks(sc.nextDouble());
        sc.nextLine();

        System.out.print("Enter Remarks: ");
        record.setRemarks(sc.nextLine());

        // Read Fee data
        System.out.print("Enter Tuition Fee: ");
        record.setTuitionFee(sc.nextDouble());
        sc.nextLine();

        System.out.print("Enter Exam Fee: ");
        record.setExamFee(sc.nextDouble());
        sc.nextLine();

        // Display student record
        System.out.println("\n" + "=".repeat(40));
        record.displayStudentRecord();

        sc.close();
    }
}