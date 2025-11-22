package ID_27265.q5;

import java.util.Scanner;

public class Charge extends Rental {
    Scanner sc;
    private double rentalCharge;
    private double penaltyCharge;

    public Charge(int id, String createdDate, String updatedDate,
                  String companyName, String address, String phoneNumber,
                  String branchName, String locationCode,
                  String vehicleType, String registrationNumber, double dailyRate,
                  String customerName, String licenseNumber, String contactNumber,
                  java.time.LocalDate rentalDate, java.time.LocalDate returnDate, int rentalDays,
                  double rentalCharge, double penaltyCharge) throws RentalDataException {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber, branchName, locationCode, vehicleType, registrationNumber, dailyRate, customerName, licenseNumber, contactNumber, rentalDate, returnDate, rentalDays);
        this.sc = new Scanner(System.in);

        // Validate and set charge attributes
        if (rentalCharge <= 0) {
            throw new RentalDataException("Rental charge must be greater than 0");
        }
        if (penaltyCharge < 0) {
            throw new RentalDataException("Penalty charge cannot be negative");
        }

        this.rentalCharge = rentalCharge;
        this.penaltyCharge = penaltyCharge;
    }

    public Charge() {
        super();
    }

    // Getters and setters with validation
    public double getRentalCharge() {
        return rentalCharge;
    }

    public void setRentalCharge(double rentalCharge) {
        while (true) {
            try {
                if (rentalCharge <= 0) {
                    System.out.print("Rental charge must be greater than 0. Please enter rental charge again: ");
                    rentalCharge = Double.parseDouble(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for rental charge: ");
            }
        }
        this.rentalCharge = rentalCharge;
    }

    public double getPenaltyCharge() {
        return penaltyCharge;
    }

    public void setPenaltyCharge(double penaltyCharge) {
        while (true) {
            try {
                if (penaltyCharge < 0) {
                    System.out.print("Penalty charge cannot be negative. Please enter penalty charge again: ");
                    penaltyCharge = Double.parseDouble(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for penalty charge: ");
            }
        }
        this.penaltyCharge = penaltyCharge;
    }
}