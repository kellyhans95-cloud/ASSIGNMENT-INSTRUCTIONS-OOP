package ID_27265.q5;

import java.util.Scanner;

public class Invoice extends Payment {
    Scanner sc;
    private double totalCharge;

    public Invoice(int id, String createdDate, String updatedDate,
                   String companyName, String address, String phoneNumber,
                   String branchName, String locationCode,
                   String vehicleType, String registrationNumber, double dailyRate,
                   String customerName, String licenseNumber, String contactNumber,
                   java.time.LocalDate rentalDate, java.time.LocalDate returnDate, int rentalDays,
                   double rentalCharge, double penaltyCharge,
                   String paymentMode, String transactionId) throws RentalDataException {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber, branchName, locationCode, vehicleType, registrationNumber, dailyRate, customerName, licenseNumber, contactNumber, rentalDate, returnDate, rentalDays, rentalCharge, penaltyCharge, paymentMode, transactionId);
        this.sc = new Scanner(System.in);

        // Validate total charge
        if (totalCharge <= 0) {
            throw new RentalDataException("Total charge must be greater than 0");
        }

        this.totalCharge = calculateTotalCharge();
    }

    public Invoice() {
        super();
    }

    // Calculate total charge
    public double calculateTotalCharge() {
        return getRentalCharge() + getPenaltyCharge();
    }

    // Getter and setter with validation
    public double getTotalCharge() {
        return totalCharge;
    }

    public void setTotalCharge(double totalCharge) {
        while (true) {
            try {
                if (totalCharge <= 0) {
                    System.out.print("Total charge must be greater than 0. Please enter total charge again: ");
                    totalCharge = Double.parseDouble(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for total charge: ");
            }
        }
        this.totalCharge = totalCharge;
    }

    // Update total charge when rental or penalty charges change
    public void updateTotalCharge() {
        this.totalCharge = calculateTotalCharge();
    }

    // Display invoice details
    public void displayInvoice() {
        System.out.println("\n=== INVOICE ===");
        System.out.println("Customer: " + getCustomerName());
        System.out.println("Vehicle: " + getVehicleType() + " (" + getRegistrationNumber() + ")");
        System.out.println("Rental Period: " + getRentalDate() + " to " + getReturnDate());
        System.out.println("Rental Days: " + getRentalDays());
        System.out.println("Rental Charge: $" + getRentalCharge());
        System.out.println("Penalty Charge: $" + getPenaltyCharge());
        System.out.println("Total Charge: $" + getTotalCharge());
        System.out.println("Payment Mode: " + getPaymentMode());
        System.out.println("Transaction ID: " + getTransactionId());
        System.out.println("================");
    }
}