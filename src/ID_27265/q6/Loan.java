package ID_27265.q6;

import java.time.LocalDate;
import java.util.Scanner;

public class Loan extends Withdrawal {
    private double loanAmount;
    private double interestRate;
    private int duration;
    Scanner sc;

    public Loan(int id, String createdDate, String updatedDate,
                String bankName, String branchCode, String address,
                String accountNumber, String accountType, double balance,
                String customerName, String email, String phoneNumber,
                String transactionId, String transactionType, double amount,
                double depositAmount, LocalDate depositDate,
                double withdrawalAmount, LocalDate withdrawalDate,
                double loanAmount, double interestRate, int duration) throws BankingDataException {
        super(id, createdDate, updatedDate, bankName, branchCode, address, accountNumber, accountType, balance, customerName, email, phoneNumber, transactionId, transactionType, amount, depositAmount, depositDate, withdrawalAmount, withdrawalDate);
        this.sc = new Scanner(System.in);

        if (loanAmount <= 0) {
            throw new BankingDataException("Loan amount must be greater than 0");
        }
        if (interestRate <= 0) {
            throw new BankingDataException("Interest rate must be greater than 0");
        }
        if (duration <= 0) {
            throw new BankingDataException("Duration must be greater than 0");
        }

        this.loanAmount = loanAmount;
        this.interestRate = interestRate;
        this.duration = duration;
    }

    public Loan() {
        super();
    }

    public double getLoanAmount() { return loanAmount; }

    public void setLoanAmount(double loanAmount) {
        while (true) {
            try {
                if (loanAmount <= 0) {
                    System.out.print("Loan amount must be greater than 0. Please enter loan amount again: ");
                    loanAmount = Double.parseDouble(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for loan amount: ");
            }
        }
        this.loanAmount = loanAmount;
    }

    public double getInterestRate() { return interestRate; }

    public void setInterestRate(double interestRate) {
        while (true) {
            try {
                if (interestRate <= 0) {
                    System.out.print("Interest rate must be greater than 0. Please enter interest rate again: ");
                    interestRate = Double.parseDouble(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for interest rate: ");
            }
        }
        this.interestRate = interestRate;
    }

    public int getDuration() { return duration; }

    public void setDuration(int duration) {
        while (true) {
            try {
                if (duration <= 0) {
                    System.out.print("Duration must be greater than 0. Please enter duration again: ");
                    duration = Integer.parseInt(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for duration: ");
            }
        }
        this.duration = duration;
    }
}