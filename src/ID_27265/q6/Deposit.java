package ID_27265.q6;

import java.time.LocalDate;
import java.util.Scanner;

public class Deposit extends Transaction {
    private double depositAmount;
    private LocalDate depositDate;
    Scanner sc;

    public Deposit(int id, String createdDate, String updatedDate,
                   String bankName, String branchCode, String address,
                   String accountNumber, String accountType, double balance,
                   String customerName, String email, String phoneNumber,
                   String transactionId, String transactionType, double amount,
                   double depositAmount, LocalDate depositDate) throws BankingDataException {
        super(id, createdDate, updatedDate, bankName, branchCode, address, accountNumber, accountType, balance, customerName, email, phoneNumber, transactionId, transactionType, amount);
        this.sc = new Scanner(System.in);

        if (depositAmount <= 0) {
            throw new BankingDataException("Deposit amount must be greater than 0");
        }
        if (depositDate == null) {
            throw new BankingDataException("Deposit date cannot be null");
        }

        this.depositAmount = depositAmount;
        this.depositDate = depositDate;
    }

    public Deposit() {
        super();
    }

    public double getDepositAmount() { return depositAmount; }

    public void setDepositAmount(double depositAmount) {
        while (true) {
            try {
                if (depositAmount <= 0) {
                    System.out.print("Deposit amount must be greater than 0. Please enter deposit amount again: ");
                    depositAmount = Double.parseDouble(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for deposit amount: ");
            }
        }
        this.depositAmount = depositAmount;
    }

    public LocalDate getDepositDate() { return depositDate; }

    public void setDepositDate(LocalDate depositDate) {
        while (depositDate == null) {
            System.out.print("Deposit date cannot be null. Please enter deposit date (YYYY-MM-DD): ");
            String input = sc.nextLine();
            try {
                depositDate = LocalDate.parse(input);
            } catch (Exception e) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            }
        }
        this.depositDate = depositDate;
    }
}