package ID_27265.q3;

public class Department extends Company{
    private String departmentName;
    private String departmentCode;

    public Department(int id, String createdDate, String updatedDate, String companyName, String address, String phoneNumber, String email, String departmentName, String departmentCode) throws Exception {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber, email);
        if(departmentName==null)
            throw new Exception("Department name is null");
        if(!departmentCode.matches("^[a-zA-Z0-9]+$")||(departmentCode.length()<3))
            throw new Exception("Department code is not valid");
        this.departmentName = departmentName;
        this.departmentCode = departmentCode;
    }

    public Department() {
        super();
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public String getDepartmentCode() {
        return departmentCode;
    }

    public void setDepartmentCode(String departmentCode) {
        this.departmentCode = departmentCode;
    }
}
