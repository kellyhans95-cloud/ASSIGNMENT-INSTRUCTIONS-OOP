package ID_27265.q4;

import java.time.LocalDate;
import java.util.Scanner;

public class Payment extends Service {
    private String paymentMethod;
    private LocalDate paymentDate;

    public Payment(int id, String createdDate, String updatedDate,
                   String hotelName, String address, String phoneNumber, String email,
                   String roomNumber, String roomType, double pricePerNight,
                   String customerName, String customerEmail, String contactNumber,
                   LocalDate bookingDate, LocalDate checkInDate, LocalDate checkOutDate,
                   String serviceName, double serviceCost,
                   String paymentMethod, LocalDate paymentDate) throws HotelDataException {
        super(id, createdDate, updatedDate, hotelName, address, phoneNumber, email, roomNumber, roomType, pricePerNight, customerName, customerEmail, contactNumber, bookingDate, checkInDate, checkOutDate, serviceName, serviceCost);
        this.sc = new Scanner(System.in);

        // Validate and set payment attributes
        if (!isValidPaymentMethod(paymentMethod)) {
            throw new HotelDataException("Payment method must be either 'Card' or 'Cash'");
        }
        if (paymentDate == null) {
            throw new HotelDataException("Payment date cannot be null");
        }

        this.paymentMethod = paymentMethod;
        this.paymentDate = paymentDate;
    }

    public Payment() {
        super();
    }

    // Validation method for payment method
    public boolean isValidPaymentMethod(String paymentMethod) {
        return paymentMethod != null &&
                (paymentMethod.equalsIgnoreCase("Card") ||
                        paymentMethod.equalsIgnoreCase("Cash"));
    }

    // Getters and setters with validation
    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        while (!isValidPaymentMethod(paymentMethod)) {
            System.out.print("Payment method must be either 'Card' or 'Cash'. Please enter payment method again: ");
            paymentMethod = sc.nextLine();
        }
        this.paymentMethod = paymentMethod;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        while (paymentDate == null) {
            System.out.print("Payment date cannot be null. Please enter payment date (YYYY-MM-DD): ");
            String input = sc.nextLine();
            try {
                paymentDate = LocalDate.parse(input);
            } catch (Exception e) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            }
        }
        this.paymentDate = paymentDate;
    }
}