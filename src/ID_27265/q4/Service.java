package ID_27265.q4;

import java.util.Scanner;

public class Service extends Booking {
    private String serviceName;
    private double serviceCost;

    public Service(int id, String createdDate, String updatedDate,
                   String hotelName, String address, String phoneNumber, String email,
                   String roomNumber, String roomType, double pricePerNight,
                   String customerName, String customerEmail, String contactNumber,
                   java.time.LocalDate bookingDate, java.time.LocalDate checkInDate, java.time.LocalDate checkOutDate,
                   String serviceName, double serviceCost) throws HotelDataException {
        super(id, createdDate, updatedDate, hotelName, address, phoneNumber, email, roomNumber, roomType, pricePerNight, customerName, customerEmail, contactNumber, bookingDate, checkInDate, checkOutDate);
        this.sc = new Scanner(System.in);

        // Validate and set service attributes
        if (serviceName == null || serviceName.trim().isEmpty()) {
            throw new HotelDataException("Service name cannot be empty");
        }
        if (serviceCost <= 0) {
            throw new HotelDataException("Service cost must be greater than 0");
        }

        this.serviceName = serviceName;
        this.serviceCost = serviceCost;
    }

    public Service() {
        super();
    }

    // Getters and setters with validation
    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        while (serviceName == null || serviceName.trim().isEmpty()) {
            System.out.print("Service name cannot be empty. Please enter service name again: ");
            serviceName = sc.nextLine();
        }
        this.serviceName = serviceName;
    }

    public double getServiceCost() {
        return serviceCost;
    }

    public void setServiceCost(double serviceCost) {
        while (serviceCost <= 0) {
            System.out.print("Service cost must be greater than 0. Please enter service cost again: ");
            serviceCost = sc.nextDouble();
            sc.nextLine(); // Clear the buffer
        }
        this.serviceCost = serviceCost;
    }
}