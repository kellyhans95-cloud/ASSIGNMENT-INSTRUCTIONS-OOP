package ID_27265.q3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        Entity en=new Entity();
        System.out.println("=== Employee Payroll System - Data Entry ===");
        System.out.println("===           ID: "+en.getId(27265)+"         ===");
        System.out.println("Please enter the following details:\n");

        // Create PayrollRecord object
        PayRollRecord payroll = new PayRollRecord();

        // Get Company Details
        System.out.println("Company Details:");
        System.out.print(" Name: ");
        payroll.setCompanyName(scanner.nextLine());

        System.out.print(" Address: ");
        payroll.setAddress(scanner.nextLine());

        System.out.print(" Phone: ");
        payroll.setPhoneNumber(scanner.nextLine());

        System.out.print(" Email: ");
        payroll.setEmail(scanner.nextLine());

        // Get Department Details
        System.out.println("\nDepartment Details:");
        System.out.print(" Department: ");
        payroll.setDepartmentName(scanner.nextLine());

        System.out.print(" Code: ");
        payroll.setDepartmentCode(scanner.nextLine());

        // Get Management Details
        System.out.println("\nManagement:");
        System.out.print(" Manager: ");
        payroll.setManagerName(scanner.nextLine());

        System.out.print(" Manager Email: ");
        payroll.setManagerEmail(scanner.nextLine());

        System.out.print(" Phone: ");
        payroll.setManagerPhone(scanner.nextLine());

        // Get Employee Details
        System.out.println("\nEmployee Details:");
        System.out.print(" Name: ");
        payroll.setEmployeeName(scanner.nextLine());

        System.out.print(" ID: ");
        payroll.setEmployeeId(scanner.nextInt());

        System.out.print(" Designation: ");
        payroll.setDesignation(scanner.nextLine());

        System.out.print(" Contact: ");
        payroll.setContactNumber(scanner.nextLine());

        // Get Attendance Details
        System.out.println("\nAttendance Details:");
        System.out.print(" Total Days: ");
        payroll.setTotalDays(scanner.nextInt());

        System.out.print(" Present Days: ");
        payroll.setPresentDays(scanner.nextInt());

        System.out.print(" Leave Days: ");
        payroll.setLeaveDays(scanner.nextInt());

        // Get Salary Breakdown
        System.out.println("\nSalary Breakdown:");
        System.out.print(" Basic Salary: $");
        payroll.setBasicSalary(scanner.nextDouble());

        System.out.print(" Housing Allowance: $");
        payroll.setHousingAllowance(scanner.nextDouble());

        System.out.print(" Transport Allowance: $");
        payroll.setTransportAllowance(scanner.nextDouble());

        System.out.print(" Tax Deduction: $");
        payroll.setTaxDeduction(scanner.nextDouble());

        System.out.print(" Loan Deduction: $");
        payroll.setLoanDeduction(scanner.nextDouble());

        scanner.nextLine(); // Clear the buffer

        // Calculate gross salary
        payroll.setGrossSalary(payroll.getBasicSalary() + payroll.getHousingAllowance() + payroll.getTransportAllowance());

        // Display all details
        System.out.println("\n\n");
        payroll.displayAllDetails();
    }
}
