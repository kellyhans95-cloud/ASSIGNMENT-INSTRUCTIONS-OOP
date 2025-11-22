package ID_27265.q3;

public class Attendance extends Employee{
    private int totalDays;
    private int presentDays;
    private int leaveDays;

    public Attendance(int id, String createdDate, String updatedDate, String companyName, String address, String phoneNumber, String email, String departmentName, String departmentCode, String managerName, String managerEmail, String managerPhone, String employeeName, int employeeId, String designation, String contactNumber, int totalDays, int presentDays, int leaveDays) throws Exception {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber, email, departmentName, departmentCode, managerName, managerEmail, managerPhone, employeeName, employeeId, designation, contactNumber);
        if(totalDays<0||presentDays<0||leaveDays<0)
            throw new Exception("Invalid Data");
        if(presentDays>=totalDays)
            throw new Exception("Present Days cannot be greater than Total Days");
        this.totalDays = totalDays;
        this.presentDays = presentDays;
        this.leaveDays = leaveDays;
    }

    public Attendance() {
        super();
    }

    public int getTotalDays() {
        return totalDays;
    }

    public void setTotalDays(int totalDays) {
        this.totalDays = totalDays;
    }

    public int getPresentDays() {
        return presentDays;
    }

    public void setPresentDays(int presentDays) {
        this.presentDays = presentDays;
    }

    public int getLeaveDays() {
        return leaveDays;
    }

    public void setLeaveDays(int leaveDays) {
        this.leaveDays = leaveDays;
    }

    public int totalDays(){
        int totalDays= getPresentDays()+getLeaveDays();
        setTotalDays(totalDays);
        return totalDays;
    }
}
