package ID_27265.q6;

import ID_27265.q3.Entity;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        AccountRecord account = new AccountRecord();

        System.out.println("== BANKING SYSTEM ==");
        System.out.println("===           ID: "+new Entity().getId(27265)+"         ===");

        // Read Bank data
        System.out.print("Enter Bank Name: ");
        account.setBankName(sc.nextLine());

        System.out.print("Enter Branch Code (min 3 chars): ");
        account.setBranchCode(sc.nextLine());

        System.out.print("Enter Bank Address: ");
        account.setAddress(sc.nextLine());

        // Read Account data
        System.out.print("Enter Account Number: ");
        account.setAccountNumber(sc.nextLine());

        System.out.print("Enter Account Type: ");
        account.setAccountType(sc.nextLine());

        System.out.print("Enter Balance: ");
        account.setBalance(sc.nextDouble());
        sc.nextLine();

        // Read Customer data
        System.out.print("Enter Customer Name: ");
        account.setCustomerName(sc.nextLine());

        System.out.print("Enter Email: ");
        account.setEmail(sc.nextLine());

        System.out.print("Enter Phone Number (10 digits): ");
        account.setPhoneNumber(sc.nextLine());

        // Read Transaction data
        System.out.print("Enter Transaction ID: ");
        account.setTransactionId(sc.nextLine());

        System.out.print("Enter Transaction Type: ");
        account.setTransactionType(sc.nextLine());

        System.out.print("Enter Transaction Amount: ");
        account.setAmount(sc.nextDouble());
        sc.nextLine();

        // Read Deposit data
        System.out.print("Enter Deposit Amount: ");
        account.setDepositAmount(sc.nextDouble());
        sc.nextLine();

        System.out.print("Enter Deposit Date (YYYY-MM-DD): ");
        account.setDepositDate(java.time.LocalDate.parse(sc.nextLine()));

        // Read Withdrawal data
        System.out.print("Enter Withdrawal Amount: ");
        account.setWithdrawalAmount(sc.nextDouble());
        sc.nextLine();

        System.out.print("Enter Withdrawal Date (YYYY-MM-DD): ");
        account.setWithdrawalDate(java.time.LocalDate.parse(sc.nextLine()));

        // Read Loan data
        System.out.print("Enter Loan Amount: ");
        account.setLoanAmount(sc.nextDouble());
        sc.nextLine();

        System.out.print("Enter Interest Rate: ");
        account.setInterestRate(sc.nextDouble());
        sc.nextLine();

        System.out.print("Enter Duration (months): ");
        account.setDuration(sc.nextInt());
        sc.nextLine();

        // Read Payment data
        System.out.print("Enter Payment Amount: ");
        account.setPaymentAmount(sc.nextDouble());
        sc.nextLine();

        System.out.print("Enter Payment Date (YYYY-MM-DD): ");
        account.setPaymentDate(java.time.LocalDate.parse(sc.nextLine()));

        // Display account record
        System.out.println("\n" + "=".repeat(40));
        account.displayAccountRecord();

        sc.close();
    }
}