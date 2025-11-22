package ID_27265.q6;

import java.util.Scanner;

public class Account extends Bank {
    private String accountNumber;
    private String accountType;
    private double balance;
    Scanner sc;

    public Account(int id, String createdDate, String updatedDate,
                   String bankName, String branchCode, String address,
                   String accountNumber, String accountType, double balance) throws BankingDataException {
        super(id, createdDate, updatedDate, bankName, branchCode, address);
        this.sc = new Scanner(System.in);

        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new BankingDataException("Account number cannot be empty");
        }
        if (accountType == null || accountType.trim().isEmpty()) {
            throw new BankingDataException("Account type cannot be empty");
        }
        if (balance < 0) {
            throw new BankingDataException("Balance cannot be negative");
        }

        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
    }

    public Account() {
        super();
    }

    public String getAccountNumber() { return accountNumber; }

    public void setAccountNumber(String accountNumber) {
        while (accountNumber == null || accountNumber.trim().isEmpty()) {
            System.out.print("Account number cannot be empty. Please enter account number again: ");
            accountNumber = sc.nextLine();
        }
        this.accountNumber = accountNumber;
    }

    public String getAccountType() { return accountType; }

    public void setAccountType(String accountType) {
        while (accountType == null || accountType.trim().isEmpty()) {
            System.out.print("Account type cannot be empty. Please enter account type again: ");
            accountType = sc.nextLine();
        }
        this.accountType = accountType;
    }

    public double getBalance() { return balance; }

    public void setBalance(double balance) {
        while (true) {
            try {
                if (balance < 0) {
                    System.out.print("Balance cannot be negative. Please enter balance again: ");
                    balance = Double.parseDouble(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for balance: ");
            }
        }
        this.balance = balance;
    }
}