package ID_27265.q5;

import java.util.Scanner;

public class Payment extends Charge {
    Scanner sc;
    private String paymentMode;
    private String transactionId;

    public Payment(int id, String createdDate, String updatedDate,
                   String companyName, String address, String phoneNumber,
                   String branchName, String locationCode,
                   String vehicleType, String registrationNumber, double dailyRate,
                   String customerName, String licenseNumber, String contactNumber,
                   java.time.LocalDate rentalDate, java.time.LocalDate returnDate, int rentalDays,
                   double rentalCharge, double penaltyCharge,
                   String paymentMode, String transactionId) throws RentalDataException {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber, branchName, locationCode, vehicleType, registrationNumber, dailyRate, customerName, licenseNumber, contactNumber, rentalDate, returnDate, rentalDays, rentalCharge, penaltyCharge);
        this.sc = new Scanner(System.in);

        // Validate and set payment attributes
        if (paymentMode == null || paymentMode.trim().isEmpty()) {
            throw new RentalDataException("Payment mode cannot be empty");
        }
        if (transactionId == null || transactionId.trim().isEmpty()) {
            throw new RentalDataException("Transaction ID cannot be empty");
        }

        this.paymentMode = paymentMode;
        this.transactionId = transactionId;
    }

    public Payment() {
        super();
    }

    // Getters and setters with validation
    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        while (paymentMode == null || paymentMode.trim().isEmpty()) {
            System.out.print("Payment mode cannot be empty. Please enter payment mode again: ");
            paymentMode = sc.nextLine();
        }
        this.paymentMode = paymentMode;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        while (transactionId == null || transactionId.trim().isEmpty()) {
            System.out.print("Transaction ID cannot be empty. Please enter transaction ID again: ");
            transactionId = sc.nextLine();
        }
        this.transactionId = transactionId;
    }
}