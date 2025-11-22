package ID_27265.q2;

import java.util.Scanner;

public class Department extends School {
    private String departmentName;
    private String departmentCode;
    Scanner sc=new Scanner(System.in);

    public Department(int id, String createdDate, String updatedDate,
                      String schoolName, String address, String phoneNumber, String email,
                      String departmentName, String departmentCode) throws SchoolDataException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email);
        this.sc = new Scanner(System.in);

        if (departmentName == null || departmentName.trim().isEmpty()) {
            throw new SchoolDataException("Department name cannot be empty");
        }
        if (!isValidDepartmentCode(departmentCode)) {
            throw new SchoolDataException("Department code must be at least 3 alphanumeric characters");
        }

        this.departmentName = departmentName;
        this.departmentCode = departmentCode;
    }

    public Department() {
        super();
    }

    private boolean isValidDepartmentCode(String code) {
        return code != null && code.length() >= 3 && code.matches("^[a-zA-Z0-9]*$");
    }

    public String getDepartmentName() { return departmentName; }

    public void setDepartmentName(String departmentName) {
        while (departmentName == null || departmentName.trim().isEmpty()) {
            System.out.print("Department name cannot be empty. Please enter department name again: ");
            departmentName = sc.nextLine();
        }
        this.departmentName = departmentName;
    }

    public String getDepartmentCode() { return departmentCode; }

    public void setDepartmentCode(String departmentCode) {
        while (!isValidDepartmentCode(departmentCode)) {
            System.out.print("Department code must be at least 3 alphanumeric characters. Please enter department code again: ");
            departmentCode = sc.nextLine();
        }
        this.departmentCode = departmentCode;
    }
}