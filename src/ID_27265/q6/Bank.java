package ID_27265.q6;

import java.util.Scanner;

public class Bank extends Entity {
    private String bankName;
    private String branchCode;
    private String address;
    Scanner sc=new Scanner(System.in);

    public Bank(int id, String createdDate, String updatedDate,
                String bankName, String branchCode, String address) throws BankingDataException {
        super(id, java.time.LocalDate.parse(createdDate), java.time.LocalDate.parse(updatedDate));
        this.sc = new Scanner(System.in);

        // Validate and set bank attributes
        if (bankName == null || bankName.trim().isEmpty()) {
            throw new BankingDataException("Bank name cannot be empty");
        }
        if (!isValidBranchCode(branchCode)) {
            throw new BankingDataException("Branch code must be at least 3 characters");
        }
        if (address == null || address.trim().isEmpty()) {
            throw new BankingDataException("Address cannot be empty");
        }

        this.bankName = bankName;
        this.branchCode = branchCode;
        this.address = address;
    }

    public Bank() {
        super();
    }

    // Validation method for branch code
    private boolean isValidBranchCode(String code) {
        return code != null && code.length() >= 3;
    }

    // Getters and setters with validation
    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        while (bankName == null || bankName.trim().isEmpty()) {
            System.out.print("Bank name cannot be empty. Please enter bank name again: ");
            bankName = sc.nextLine();
        }
        this.bankName = bankName;
    }

    public String getBranchCode() {
        return branchCode;
    }

    public void setBranchCode(String branchCode) {
        while (!isValidBranchCode(branchCode)) {
            System.out.print("Branch code must be at least 3 characters. Please enter branch code again: ");
            branchCode = sc.nextLine();
        }
        this.branchCode = branchCode;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        while (address == null || address.trim().isEmpty()) {
            System.out.print("Address cannot be empty. Please enter address again: ");
            address = sc.nextLine();
        }
        this.address = address;
    }
}