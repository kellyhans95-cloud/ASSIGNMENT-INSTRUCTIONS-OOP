package ID_27265.q5;

import ID_27265.q3.Entity;

public class RentalRecord extends Invoice {
    public RentalRecord(int id, String createdDate, String updatedDate,
                        String companyName, String address, String phoneNumber,
                        String branchName, String locationCode,
                        String vehicleType, String registrationNumber, double dailyRate,
                        String customerName, String licenseNumber, String contactNumber,
                        java.time.LocalDate rentalDate, java.time.LocalDate returnDate, int rentalDays,
                        double rentalCharge, double penaltyCharge,
                        String paymentMode, String transactionId) throws RentalDataException {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber, branchName, locationCode, vehicleType, registrationNumber, dailyRate, customerName, licenseNumber, contactNumber, rentalDate, returnDate, rentalDays, rentalCharge, penaltyCharge, paymentMode, transactionId);
    }

    public RentalRecord() {
        super();
    }

    // Override calculateTotalCharge method
    @Override
    public double calculateTotalCharge() {
        return getRentalCharge() + getPenaltyCharge();
    }

    // Display complete rental record
    public void displayRentalRecord() {
        System.out.println("\n=== COMPLETE RENTAL RECORD ===");
        System.out.println("Company: " + getCompanyName());
        System.out.println("Branch: " + getBranchName() + " (" + getLocationCode() + ")");
        System.out.println("Vehicle: " + getVehicleType() + " - " + getRegistrationNumber());
        System.out.println("Daily Rate: $" + getDailyRate());
        System.out.println("Customer: " + getCustomerName());
        System.out.println("License: " + getLicenseNumber() + " | Contact: " + getContactNumber());
        System.out.println("Rental Period: " + getRentalDate() + " to " + getReturnDate() + " (" + getRentalDays() + " days)");
        System.out.println("Charges - Rental: $" + getRentalCharge() + ", Penalty: $" + getPenaltyCharge());
        System.out.println("Total Charge: $" + calculateTotalCharge());
        System.out.println("Payment: " + getPaymentMode() + " (Txn: " + getTransactionId() + ")");
        System.out.println("=================================");
        System.out.println("===           ID: "+new Entity().getId(27265)+"         ===");
    }
}