package ID_27265.q5;

import ID_27265.q3.Entity;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        RentalRecord rental = new RentalRecord();

        System.out.println("== VEHICLE RENTAL SYSTEM ==");
        System.out.println("===           ID: "+new Entity().getId(27265)+"         ===");

        // Read Company data
        System.out.print("Enter Company Name: ");
        rental.setCompanyName(sc.nextLine());

        System.out.print("Enter Company Address: ");
        rental.setAddress(sc.nextLine());

        System.out.print("Enter Company Phone (10 digits): ");
        rental.setPhoneNumber(sc.nextLine());

        // Read Branch data
        System.out.print("Enter Branch Name: ");
        rental.setBranchName(sc.nextLine());

        System.out.print("Enter Location Code (min 3 chars): ");
        rental.setLocationCode(sc.nextLine());

        // Read Vehicle data
        System.out.print("Enter Vehicle Type: ");
        rental.setVehicleType(sc.nextLine());

        System.out.print("Enter Registration Number: ");
        rental.setRegistrationNumber(sc.nextLine());

        System.out.print("Enter Daily Rate: ");
        rental.setDailyRate(sc.nextDouble());
        sc.nextLine(); // Clear buffer

        // Read Customer data
        System.out.print("Enter Customer Name: ");
        rental.setCustomerName(sc.nextLine());

        System.out.print("Enter License Number: ");
        rental.setLicenseNumber(sc.nextLine());

        System.out.print("Enter Contact Number (10 digits): ");
        rental.setContactNumber(sc.nextLine());

        // Read Rental data
        System.out.print("Enter Rental Date (YYYY-MM-DD): ");
        rental.setRentalDate(java.time.LocalDate.parse(sc.nextLine()));

        System.out.print("Enter Return Date (YYYY-MM-DD): ");
        rental.setReturnDate(java.time.LocalDate.parse(sc.nextLine()));

        System.out.print("Enter Rental Days: ");
        rental.setRentalDays(sc.nextInt());
        sc.nextLine(); // Clear buffer

        // Read Charge data
        System.out.print("Enter Rental Charge: ");
        rental.setRentalCharge(sc.nextDouble());
        sc.nextLine(); // Clear buffer

        System.out.print("Enter Penalty Charge: ");
        rental.setPenaltyCharge(sc.nextDouble());
        sc.nextLine(); // Clear buffer

        // Read Payment data
        System.out.print("Enter Payment Mode: ");
        rental.setPaymentMode(sc.nextLine());

        System.out.print("Enter Transaction ID: ");
        rental.setTransactionId(sc.nextLine());

        // Update total charge
        rental.updateTotalCharge();

        // Display the complete rental record
        System.out.println("\n" + "=".repeat(40));
        rental.displayRentalRecord();

        sc.close();
    }
}