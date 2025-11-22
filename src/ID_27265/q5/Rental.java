package ID_27265.q5;

import java.time.LocalDate;
import java.util.Scanner;

public class Rental extends Customer {
    Scanner sc;
    private LocalDate rentalDate;
    private LocalDate returnDate;
    private int rentalDays;

    public Rental(int id, String createdDate, String updatedDate,
                  String companyName, String address, String phoneNumber,
                  String branchName, String locationCode,
                  String vehicleType, String registrationNumber, double dailyRate,
                  String customerName, String licenseNumber, String contactNumber,
                  LocalDate rentalDate, LocalDate returnDate, int rentalDays) throws RentalDataException {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber, branchName, locationCode, vehicleType, registrationNumber, dailyRate, customerName, licenseNumber, contactNumber);
        this.sc = new Scanner(System.in);

        // Validate and set rental attributes
        if (rentalDate == null) {
            throw new RentalDataException("Rental date cannot be null");
        }
        if (returnDate == null) {
            throw new RentalDataException("Return date cannot be null");
        }
        if (rentalDays <= 0) {
            throw new RentalDataException("Rental days must be greater than 0");
        }
        if (returnDate.isBefore(rentalDate)) {
            throw new RentalDataException("Return date cannot be before rental date");
        }

        this.rentalDate = rentalDate;
        this.returnDate = returnDate;
        this.rentalDays = rentalDays;
    }

    public Rental() {
        super();
    }

    // Getters and setters with validation
    public LocalDate getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(LocalDate rentalDate) {
        while (rentalDate == null) {
            System.out.print("Rental date cannot be null. Please enter rental date (YYYY-MM-DD): ");
            String input = sc.nextLine();
            try {
                rentalDate = LocalDate.parse(input);
            } catch (Exception e) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            }
        }
        this.rentalDate = rentalDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        while (returnDate == null || (rentalDate != null && returnDate.isBefore(rentalDate))) {
            if (returnDate == null) {
                System.out.print("Return date cannot be null. Please enter return date (YYYY-MM-DD): ");
            } else {
                System.out.print("Return date cannot be before rental date. Please enter return date again (YYYY-MM-DD): ");
            }
            String input = sc.nextLine();
            try {
                returnDate = LocalDate.parse(input);
            } catch (Exception e) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            }
        }
        this.returnDate = returnDate;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public void setRentalDays(int rentalDays) {
        while (true) {
            try {
                if (rentalDays <= 0) {
                    System.out.print("Rental days must be greater than 0. Please enter rental days again: ");
                    rentalDays = Integer.parseInt(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for rental days: ");
            }
        }
        this.rentalDays = rentalDays;
    }
}