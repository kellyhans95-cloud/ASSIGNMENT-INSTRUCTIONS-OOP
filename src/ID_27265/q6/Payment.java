package ID_27265.q6;

import java.time.LocalDate;
import java.util.Scanner;

public class Payment extends Loan {
    private double paymentAmount;
    private LocalDate paymentDate;
    Scanner sc;

    public Payment(int id, String createdDate, String updatedDate,
                   String bankName, String branchCode, String address,
                   String accountNumber, String accountType, double balance,
                   String customerName, String email, String phoneNumber,
                   String transactionId, String transactionType, double amount,
                   double depositAmount, LocalDate depositDate,
                   double withdrawalAmount, LocalDate withdrawalDate,
                   double loanAmount, double interestRate, int duration,
                   double paymentAmount, LocalDate paymentDate) throws BankingDataException {
        super(id, createdDate, updatedDate, bankName, branchCode, address, accountNumber, accountType, balance, customerName, email, phoneNumber, transactionId, transactionType, amount, depositAmount, depositDate, withdrawalAmount, withdrawalDate, loanAmount, interestRate, duration);
        this.sc = new Scanner(System.in);

        if (paymentAmount <= 0) {
            throw new BankingDataException("Payment amount must be greater than 0");
        }
        if (paymentDate == null) {
            throw new BankingDataException("Payment date cannot be null");
        }

        this.paymentAmount = paymentAmount;
        this.paymentDate = paymentDate;
    }

    public Payment() {
        super();
    }

    public double getPaymentAmount() { return paymentAmount; }

    public void setPaymentAmount(double paymentAmount) {
        while (true) {
            try {
                if (paymentAmount <= 0) {
                    System.out.print("Payment amount must be greater than 0. Please enter payment amount again: ");
                    paymentAmount = Double.parseDouble(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for payment amount: ");
            }
        }
        this.paymentAmount = paymentAmount;
    }

    public LocalDate getPaymentDate() { return paymentDate; }

    public void setPaymentDate(LocalDate paymentDate) {
        while (paymentDate == null) {
            System.out.print("Payment date cannot be null. Please enter payment date (YYYY-MM-DD): ");
            String input = sc.nextLine();
            try {
                paymentDate = LocalDate.parse(input);
            } catch (Exception e) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            }
        }
        this.paymentDate = paymentDate;
    }
}