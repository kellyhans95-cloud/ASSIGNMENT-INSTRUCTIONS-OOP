package ID_27265.q1;

import java.util.Scanner;

public class Department extends Hospital {
    private String departmentName;
    private String departmentCode;
    Scanner sc=new Scanner(System.in);

    public Department(int id, String createdDate, String updatedDate,
                      String hospitalName, String address, String phoneNumber, String email,
                      String departmentName, String departmentCode) throws HospitalDataException {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email);
        this.sc = new Scanner(System.in);

        if (departmentName == null || departmentName.trim().isEmpty()) {
            throw new HospitalDataException("Department name cannot be empty");
        }
        if (!isValidDepartmentCode(departmentCode)) {
            throw new HospitalDataException("Department code must be alphanumeric and at least 3 characters");
        }

        this.departmentName = departmentName;
        this.departmentCode = departmentCode;
    }

    public Department() {
        super();
    }

    private boolean isValidDepartmentCode(String code) {
        return code != null && code.matches("^[a-zA-Z0-9]{3,}$");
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
            System.out.print("Department code must be alphanumeric and at least 3 characters. Please enter department code again: ");
            departmentCode = sc.nextLine();
        }
        this.departmentCode = departmentCode;
    }
}