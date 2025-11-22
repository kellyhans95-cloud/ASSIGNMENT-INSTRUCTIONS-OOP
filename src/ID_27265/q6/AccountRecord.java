package ID_27265.q6;

import ID_27265.q3.Entity;

import java.time.LocalDate;

public class AccountRecord extends Payment {
    public AccountRecord(int id, String createdDate, String updatedDate,
                         String bankName, String branchCode, String address,
                         String accountNumber, String accountType, double balance,
                         String customerName, String email, String phoneNumber,
                         String transactionId, String transactionType, double amount,
                         double depositAmount, LocalDate depositDate,
                         double withdrawalAmount, LocalDate withdrawalDate,
                         double loanAmount, double interestRate, int duration,
                         double paymentAmount, LocalDate paymentDate) throws BankingDataException {
        super(id, createdDate, updatedDate, bankName, branchCode, address, accountNumber, accountType, balance, customerName, email, phoneNumber, transactionId, transactionType, amount, depositAmount, depositDate, withdrawalAmount, withdrawalDate, loanAmount, interestRate, duration, paymentAmount, paymentDate);
    }

    public AccountRecord() {
        super();
    }

    // Calculate interest as specified: (loanAmount × interestRate × duration)/100
    public double calculateInterest() {
        return (getLoanAmount() * getInterestRate() * getDuration()) / 100;
    }

    // Display account record
    public void displayAccountRecord() {
        System.out.println("\n=== ACCOUNT RECORD ===");
        System.out.println("Bank: " + getBankName() + " (" + getBranchCode() + ")");
        System.out.println("Customer: " + getCustomerName());
        System.out.println("Account: " + getAccountNumber() + " (" + getAccountType() + ")");
        System.out.println("Balance: $" + getBalance());
        System.out.println("Loan Details:");
        System.out.println("  Amount: $" + getLoanAmount());
        System.out.println("  Interest Rate: " + getInterestRate() + "%");
        System.out.println("  Duration: " + getDuration() + " months");
        System.out.println("  Total Interest: $" + calculateInterest());
        System.out.println("=====================");
        System.out.println("===           ID: "+new Entity().getId(27265)+"         ===");
    }
}