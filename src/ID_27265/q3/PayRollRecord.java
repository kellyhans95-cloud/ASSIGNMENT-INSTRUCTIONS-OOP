package ID_27265.q3;

public class PayRollRecord extends Salary{
    public PayRollRecord(int id, String createdDate, String updatedDate, String companyName, String address, String phoneNumber, String email, String departmentName, String departmentCode, String managerName, String managerEmail, String managerPhone, String employeeName, int employeeId, String designation, String contactNumber, int totalDays, int presentDays, int leaveDays, double housingAllowance, double transportAllowance, double taxDeduction, double loanDeduction, double basicSalary, double grossSalary, double netSalary) throws Exception {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber, email, departmentName, departmentCode, managerName, managerEmail, managerPhone, employeeName, employeeId, designation, contactNumber, totalDays, presentDays, leaveDays, housingAllowance, transportAllowance, taxDeduction, loanDeduction, basicSalary, grossSalary, netSalary);
    }

    public PayRollRecord() {
        super();
    }

    public double calculateNetSalary(){
        double salary=getBasicSalary()+(getHousingAllowance()+getTransportAllowance())-(getLoanDeduction()+getTaxDeduction());
        setBasicSalary(salary);
        return salary;
    }
    public void displayAllDetails() {
        System.out.println("=== Employee Payroll System - Records ===");

        System.out.println("Company Details:");
        System.out.println(" Name: " + getCompanyName());
        System.out.println(" Address: " + getAddress());
        System.out.println(" Phone: " + getPhoneNumber());
        System.out.println(" Email: " + getEmail());

        System.out.println("\nDepartment Details:");
        System.out.println(" Department: " + getDepartmentName());
        System.out.println(" Code: " + getDepartmentCode());

        System.out.println("\nManagement:");
        System.out.println(" Manager: " + getManagerName() + " (" + getManagerEmail() + ")");
        System.out.println(" Phone: " + getManagerPhone());

        System.out.println("\nEmployee Details:");
        System.out.println(" Name: " + getEmployeeName());
        System.out.println(" ID: " + getEmployeeId());
        System.out.println(" Designation: " + getDesignation());
        System.out.println(" Contact: " + getContactNumber());

        System.out.println("\nAttendance Details:");
        System.out.println(" Total Days: " + getTotalDays());
        System.out.println(" Present Days: " + getPresentDays());
        System.out.println(" Leave Days: " + getLeaveDays());

        System.out.println("\nSalary Breakdown:");
        System.out.println(" Basic Salary: $" + getBasicSalary());
        System.out.println(" Housing Allowance: $" + getHousingAllowance());
        System.out.println(" Transport Allowance: $" + getTransportAllowance());
        System.out.println(" Tax Deduction: $" + getTaxDeduction());
        System.out.println(" Loan Deduction: $" + getLoanDeduction());

        System.out.println("\nFinal Payroll:");
        System.out.println(" Gross Salary: $" + getGrossSalary());
        System.out.println(" Net Salary: $" + calculateNetSalary());
        System.out.println(" Generated Date: " + java.time.LocalDate.now());
        System.out.println("===           ID: "+new Entity().getId(27265)+"         ===");
    }
}
