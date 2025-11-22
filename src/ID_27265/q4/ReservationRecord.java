package ID_27265.q4;

import ID_27265.q3.Entity;

public class ReservationRecord extends Feedback {
    public ReservationRecord(int id, String createdDate, String updatedDate,
                             String hotelName, String address, String phoneNumber, String email,
                             String roomNumber, String roomType, double pricePerNight,
                             String customerName, String customerEmail, String contactNumber,
                             java.time.LocalDate bookingDate, java.time.LocalDate checkInDate, java.time.LocalDate checkOutDate,
                             String serviceName, double serviceCost,
                             String paymentMethod, java.time.LocalDate paymentDate,
                             double roomCharge, double serviceCharge,
                             int rating, String comments) throws HotelDataException {
        super(id, createdDate, updatedDate, hotelName, address, phoneNumber, email, roomNumber, roomType, pricePerNight, customerName, customerEmail, contactNumber, bookingDate, checkInDate, checkOutDate, serviceName, serviceCost, paymentMethod, paymentDate, roomCharge, serviceCharge, rating, comments);
    }

    public ReservationRecord() {
        super();
    }

    // Method to generate bill as specified in requirements
    public double generateBill() {
        return getRoomCharge() + getServiceCharge();
    }

    // Display complete reservation record
    public void displayReservationRecord() {
        System.out.println("\n=== COMPLETE RESERVATION RECORD ===");
        System.out.println("Hotel: " + getHotelName());
        System.out.println("Address: " + getAddress());
        System.out.println("Room: " + getRoomNumber() + " (" + getRoomType() + ")");
        System.out.println("Customer: " + getCustomerName());
        System.out.println("Contact: " + getContactNumber() + " | " + getCustomerEmail());
        System.out.println("Booking Dates: " + getBookingDate() + " to " + getCheckOutDate());
        System.out.println("Service: " + getServiceName() + " - $" + getServiceCost());
        System.out.println("Payment: " + getPaymentMethod() + " on " + getPaymentDate());
        System.out.println("Room Charge: $" + getRoomCharge());
        System.out.println("Service Charge: $" + getServiceCharge());
        System.out.println("Total Bill: $" + generateBill());
        System.out.println("Rating: " + getRating() + "/5 - " + getRatingDescription());
        System.out.println("Comments: " + getComments());
        System.out.println("===================================");
        System.out.println("===           ID: "+new Entity().getId(27265)+"         ===");
    }

    // Override displayBill to use generateBill method
    @Override
    public void displayBill() {
        System.out.println("\n=== BILL SUMMARY ===");
        System.out.println("Room Charge: $" + getRoomCharge());
        System.out.println("Service Charge: $" + getServiceCharge());
        System.out.println("Total Bill: $" + generateBill());
        System.out.println("====================");
    }
}