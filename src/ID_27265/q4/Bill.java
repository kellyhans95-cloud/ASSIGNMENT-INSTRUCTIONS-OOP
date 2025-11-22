package ID_27265.q4;

import java.util.Scanner;

public class Bill extends Payment {
    private double roomCharge;
    private double serviceCharge;
    private double totalBill;

    public Bill(int id, String createdDate, String updatedDate,
                String hotelName, String address, String phoneNumber, String email,
                String roomNumber, String roomType, double pricePerNight,
                String customerName, String customerEmail, String contactNumber,
                java.time.LocalDate bookingDate, java.time.LocalDate checkInDate, java.time.LocalDate checkOutDate,
                String serviceName, double serviceCost,
                String paymentMethod, java.time.LocalDate paymentDate,
                double roomCharge, double serviceCharge) throws HotelDataException {
        super(id, createdDate, updatedDate, hotelName, address, phoneNumber, email, roomNumber, roomType, pricePerNight, customerName, customerEmail, contactNumber, bookingDate, checkInDate, checkOutDate, serviceName, serviceCost, paymentMethod, paymentDate);
        this.sc = new Scanner(System.in);

        // Validate and set bill attributes
        if (roomCharge <= 0) {
            throw new HotelDataException("Room charge must be greater than 0");
        }
        if (serviceCharge < 0) {
            throw new HotelDataException("Service charge cannot be negative");
        }

        this.roomCharge = roomCharge;
        this.serviceCharge = serviceCharge;
        this.totalBill = roomCharge + serviceCharge;
    }

    public Bill() {

    }

    // Getters and setters with validation
    public double getRoomCharge() {
        return roomCharge;
    }

    public void setRoomCharge(double roomCharge) {
        while (roomCharge <= 0) {
            System.out.print("Room charge must be greater than 0. Please enter room charge again: ");
            roomCharge = sc.nextDouble();
            sc.nextLine(); // Clear the buffer
        }
        this.roomCharge = roomCharge;
        calculateTotalBill();
    }

    public double getServiceCharge() {
        return serviceCharge;
    }

    public void setServiceCharge(double serviceCharge) {
        while (serviceCharge < 0) {
            System.out.print("Service charge cannot be negative. Please enter service charge again: ");
            serviceCharge = sc.nextDouble();
            sc.nextLine(); // Clear the buffer
        }
        this.serviceCharge = serviceCharge;
        calculateTotalBill();
    }

    public double getTotalBill() {
        return totalBill;
    }

    // Private method to calculate total bill
    private void calculateTotalBill() {
        this.totalBill = this.roomCharge + this.serviceCharge;
    }

    // Display bill information
    public void displayBill() {
        System.out.println("\n=== BILL SUMMARY ===");
        System.out.println("Room Charge: $" + roomCharge);
        System.out.println("Service Charge: $" + serviceCharge);
        System.out.println("Total Bill: $" + totalBill);
        System.out.println("====================");
    }
}