package ID_27265.q3;

public class Manager extends Department{
    private String managerName;
    private String managerEmail;
    private String managerPhone;

    public Manager(int id, String createdDate, String updatedDate, String companyName, String address, String phoneNumber, String email, String departmentName, String departmentCode, String managerName, String managerEmail, String managerPhone) throws Exception {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber, email, departmentName, departmentCode);
        if(managerName==null||managerEmail==null||managerPhone==null)
            throw  new Exception("Data not found");
        if(!managerEmail.matches("^[a-zA-Z0-9._-]+@gmail\\.com$"))
            throw   new Exception("Invalid Email");
        if(!managerPhone.matches("[0-9]{10}"))
            throw   new Exception("Invalid phone number");
        this.managerName = managerName;
        this.managerEmail = managerEmail;
        this.managerPhone = managerPhone;
    }

    public Manager() {
        super();
    }

    public String getManagerName() {
        return managerName;
    }

    public void setManagerName(String managerName) {
        this.managerName = managerName;
    }

    public String getManagerEmail() {
        return managerEmail;
    }

    public void setManagerEmail(String managerEmail) {
        this.managerEmail = managerEmail;
    }

    public String getManagerPhone() {
        return managerPhone;
    }

    public void setManagerPhone(String managerPhone) {
        this.managerPhone = managerPhone;
    }
}
