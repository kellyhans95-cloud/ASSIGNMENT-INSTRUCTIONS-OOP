package ID_27265.q4;

import java.time.LocalDate;
import java.util.Scanner;

public class Booking extends Customer {
    private LocalDate bookingDate;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;

    public Booking(int id, String createdDate, String updatedDate,
                   String hotelName, String address, String phoneNumber, String email,
                   String roomNumber, String roomType, double pricePerNight,
                   String customerName, String customerEmail, String contactNumber,
                   LocalDate bookingDate, LocalDate checkInDate, LocalDate checkOutDate) throws HotelDataException {
        super(id, createdDate, updatedDate, hotelName, address, phoneNumber, email, roomNumber, roomType, pricePerNight, customerName, customerEmail, contactNumber);
        this.sc = new Scanner(System.in);

        // Validate and set booking attributes
        if (bookingDate == null) {
            throw new HotelDataException("Booking date cannot be null");
        }
        if (checkInDate == null) {
            throw new HotelDataException("Check-in date cannot be null");
        }
        if (checkOutDate == null) {
            throw new HotelDataException("Check-out date cannot be null");
        }
        if (checkInDate.isBefore(bookingDate)) {
            throw new HotelDataException("Check-in date cannot be before booking date");
        }
        if (checkOutDate.isBefore(checkInDate) || checkOutDate.isEqual(checkInDate)) {
            throw new HotelDataException("Check-out date must be after check-in date");
        }

        this.bookingDate = bookingDate;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
    }

    public Booking() {
        super();
    }

    // Getters and setters with validation
    public LocalDate getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(LocalDate bookingDate) {
        while (bookingDate == null) {
            System.out.print("Booking date cannot be null. Please enter booking date (YYYY-MM-DD): ");
            String input = sc.nextLine();
            try {
                bookingDate = LocalDate.parse(input);
            } catch (Exception e) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            }
        }
        this.bookingDate = bookingDate;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(LocalDate checkInDate) {
        while (checkInDate == null || (bookingDate != null && checkInDate.isBefore(bookingDate))) {
            if (checkInDate == null) {
                System.out.print("Check-in date cannot be null. Please enter check-in date (YYYY-MM-DD): ");
            } else {
                System.out.print("Check-in date cannot be before booking date. Please enter check-in date again (YYYY-MM-DD): ");
            }
            String input = sc.nextLine();
            try {
                checkInDate = LocalDate.parse(input);
            } catch (Exception e) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            }
        }
        this.checkInDate = checkInDate;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(LocalDate checkOutDate) {
        while (checkOutDate == null || (checkInDate != null && (checkOutDate.isBefore(checkInDate) || checkOutDate.isEqual(checkInDate)))) {
            if (checkOutDate == null) {
                System.out.print("Check-out date cannot be null. Please enter check-out date (YYYY-MM-DD): ");
            } else {
                System.out.print("Check-out date must be after check-in date. Please enter check-out date again (YYYY-MM-DD): ");
            }
            String input = sc.nextLine();
            try {
                checkOutDate = LocalDate.parse(input);
            } catch (Exception e) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            }
        }
        this.checkOutDate = checkOutDate;
    }
}