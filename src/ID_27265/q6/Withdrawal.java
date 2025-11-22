package ID_27265.q6;

import java.time.LocalDate;
import java.util.Scanner;

public class Withdrawal extends Deposit {
    private double withdrawalAmount;
    private LocalDate withdrawalDate;
    Scanner sc;

    public Withdrawal(int id, String createdDate, String updatedDate,
                      String bankName, String branchCode, String address,
                      String accountNumber, String accountType, double balance,
                      String customerName, String email, String phoneNumber,
                      String transactionId, String transactionType, double amount,
                      double depositAmount, LocalDate depositDate,
                      double withdrawalAmount, LocalDate withdrawalDate) throws BankingDataException {
        super(id, createdDate, updatedDate, bankName, branchCode, address, accountNumber, accountType, balance, customerName, email, phoneNumber, transactionId, transactionType, amount, depositAmount, depositDate);
        this.sc = new Scanner(System.in);

        if (withdrawalAmount <= 0) {
            throw new BankingDataException("Withdrawal amount must be greater than 0");
        }
        if (withdrawalDate == null) {
            throw new BankingDataException("Withdrawal date cannot be null");
        }

        this.withdrawalAmount = withdrawalAmount;
        this.withdrawalDate = withdrawalDate;
    }

    public Withdrawal() {
        super();
    }

    public double getWithdrawalAmount() { return withdrawalAmount; }

    public void setWithdrawalAmount(double withdrawalAmount) {
        while (true) {
            try {
                if (withdrawalAmount <= 0) {
                    System.out.print("Withdrawal amount must be greater than 0. Please enter withdrawal amount again: ");
                    withdrawalAmount = Double.parseDouble(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for withdrawal amount: ");
            }
        }
        this.withdrawalAmount = withdrawalAmount;
    }

    public LocalDate getWithdrawalDate() { return withdrawalDate; }

    public void setWithdrawalDate(LocalDate withdrawalDate) {
        while (withdrawalDate == null) {
            System.out.print("Withdrawal date cannot be null. Please enter withdrawal date (YYYY-MM-DD): ");
            String input = sc.nextLine();
            try {
                withdrawalDate = LocalDate.parse(input);
            } catch (Exception e) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            }
        }
        this.withdrawalDate = withdrawalDate;
    }
}