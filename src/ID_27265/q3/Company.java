package ID_27265.q3;

public class Company extends Entity{
    private String companyName;
    private String address;
    private String phoneNumber;
    private String email;

    public Company(int id, String createdDate, String updatedDate, String companyName, String address, String phoneNumber, String email) throws Exception {
        super(id, createdDate, updatedDate);
        if(companyName==null || address == null)
            throw new Exception("Invalid Data");
        if(phoneNumber.length()!=10||!phoneNumber.matches("[0-9]{10}"))
            throw new Exception("Invalid Phone Number");
        if(!email.matches("^[a-zA-Z0-9._-]+@gmail\\.com$"))
            throw new Exception("Invalid Email");
        this.companyName = companyName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public Company() {
        super();
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;

    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

