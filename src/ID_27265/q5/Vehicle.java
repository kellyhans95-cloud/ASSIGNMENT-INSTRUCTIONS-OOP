package ID_27265.q5;

import java.util.Scanner;

public class Vehicle extends Branch {
    private String vehicleType;
    private String registrationNumber;
    private double dailyRate;
    Scanner sc;

    public Vehicle(int id, String createdDate, String updatedDate,
                   String companyName, String address, String phoneNumber,
                   String branchName, String locationCode,
                   String vehicleType, String registrationNumber, double dailyRate) throws RentalDataException {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber, branchName, locationCode);
        this.sc = new Scanner(System.in);

        // Validate and set vehicle attributes
        if (vehicleType == null || vehicleType.trim().isEmpty()) {
            throw new RentalDataException("Vehicle type cannot be empty");
        }
        if (registrationNumber == null || registrationNumber.trim().isEmpty()) {
            throw new RentalDataException("Registration number cannot be empty");
        }
        if (dailyRate <= 0) {
            throw new RentalDataException("Daily rate must be greater than 0");
        }

        this.vehicleType = vehicleType;
        this.registrationNumber = registrationNumber;
        this.dailyRate = dailyRate;
    }

    public Vehicle() {
        super();
    }

    // Getters and setters with validation
    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        while (vehicleType == null || vehicleType.trim().isEmpty()) {
            System.out.print("Vehicle type cannot be empty. Please enter vehicle type again: ");
            vehicleType = sc.nextLine();
        }
        this.vehicleType = vehicleType;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        while (registrationNumber == null || registrationNumber.trim().isEmpty()) {
            System.out.print("Registration number cannot be empty. Please enter registration number again: ");
            registrationNumber = sc.nextLine();
        }
        this.registrationNumber = registrationNumber;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public void setDailyRate(double dailyRate) {
        while (true) {
            try {
                if (dailyRate <= 0) {
                    System.out.print("Daily rate must be greater than 0. Please enter daily rate again: ");
                    dailyRate = Double.parseDouble(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for daily rate: ");
            }
        }
        this.dailyRate = dailyRate;
    }
}