package ID_27265.q6;

import java.util.Scanner;

public class Transaction extends Customer {
    private String transactionId;
    private String transactionType;
    private double amount;
    Scanner sc;

    public Transaction(int id, String createdDate, String updatedDate,
                       String bankName, String branchCode, String address,
                       String accountNumber, String accountType, double balance,
                       String customerName, String email, String phoneNumber,
                       String transactionId, String transactionType, double amount) throws BankingDataException {
        super(id, createdDate, updatedDate, bankName, branchCode, address, accountNumber, accountType, balance, customerName, email, phoneNumber);
        this.sc = new Scanner(System.in);

        if (transactionId == null || transactionId.trim().isEmpty()) {
            throw new BankingDataException("Transaction ID cannot be empty");
        }
        if (transactionType == null || transactionType.trim().isEmpty()) {
            throw new BankingDataException("Transaction type cannot be empty");
        }
        if (amount <= 0) {
            throw new BankingDataException("Amount must be greater than 0");
        }

        this.transactionId = transactionId;
        this.transactionType = transactionType;
        this.amount = amount;
    }

    public Transaction() {
        super();
    }

    public String getTransactionId() { return transactionId; }

    public void setTransactionId(String transactionId) {
        while (transactionId == null || transactionId.trim().isEmpty()) {
            System.out.print("Transaction ID cannot be empty. Please enter transaction ID again: ");
            transactionId = sc.nextLine();
        }
        this.transactionId = transactionId;
    }

    public String getTransactionType() { return transactionType; }

    public void setTransactionType(String transactionType) {
        while (transactionType == null || transactionType.trim().isEmpty()) {
            System.out.print("Transaction type cannot be empty. Please enter transaction type again: ");
            transactionType = sc.nextLine();
        }
        this.transactionType = transactionType;
    }

    public double getAmount() { return amount; }

    public void setAmount(double amount) {
        while (true) {
            try {
                if (amount <= 0) {
                    System.out.print("Amount must be greater than 0. Please enter amount again: ");
                    amount = Double.parseDouble(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for amount: ");
            }
        }
        this.amount = amount;
    }
}