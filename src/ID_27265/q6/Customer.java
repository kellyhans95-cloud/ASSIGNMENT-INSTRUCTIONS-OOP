package ID_27265.q6;

import java.util.Scanner;

public class Customer extends Account {
    private String customerName;
    private String email;
    private String phoneNumber;
    Scanner sc;

    public Customer(int id, String createdDate, String updatedDate,
                    String bankName, String branchCode, String address,
                    String accountNumber, String accountType, double balance,
                    String customerName, String email, String phoneNumber) throws BankingDataException {
        super(id, createdDate, updatedDate, bankName, branchCode, address, accountNumber, accountType, balance);
        this.sc = new Scanner(System.in);

        if (customerName == null || customerName.trim().isEmpty()) {
            throw new BankingDataException("Customer name cannot be empty");
        }
        if (!isValidEmail(email)) {
            throw new BankingDataException("Invalid email format");
        }
        if (!isValidPhoneNumber(phoneNumber)) {
            throw new BankingDataException("Invalid phone number format");
        }

        this.customerName = customerName;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public Customer() {
        super();
    }

    private boolean isValidEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }

    private boolean isValidPhoneNumber(String phone) {
        return phone != null && phone.matches("^[0-9]{10}$");
    }

    public String getCustomerName() { return customerName; }

    public void setCustomerName(String customerName) {
        while (customerName == null || customerName.trim().isEmpty()) {
            System.out.print("Customer name cannot be empty. Please enter customer name again: ");
            customerName = sc.nextLine();
        }
        this.customerName = customerName;
    }

    public String getEmail() { return email; }

    public void setEmail(String email) {
        while (!isValidEmail(email)) {
            System.out.print("Invalid email format. Please enter email again: ");
            email = sc.nextLine();
        }
        this.email = email;
    }

    public String getPhoneNumber() { return phoneNumber; }

    public void setPhoneNumber(String phoneNumber) {
        while (!isValidPhoneNumber(phoneNumber)) {
            System.out.print("Phone number must be 10 digits. Please enter phone number again: ");
            phoneNumber = sc.nextLine();
        }
        this.phoneNumber = phoneNumber;
    }
}