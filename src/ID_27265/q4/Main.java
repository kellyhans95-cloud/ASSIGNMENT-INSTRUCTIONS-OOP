package ID_27265.q4;

import ID_27265.q3.Entity;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ReservationRecord reservation = new ReservationRecord();

        System.out.println("=== HOTEL RESERVATION SYSTEM ===");
        System.out.println("===           ID: "+new Entity().getId(27265)+"         ===");

        // Read Hotel data
        System.out.print("Enter Hotel Name: ");
        reservation.setHotelName(sc.nextLine());

        System.out.print("Enter Hotel Address: ");
        reservation.setAddress(sc.nextLine());

        System.out.print("Enter Hotel Phone (10 digits): ");
        reservation.setPhoneNumber(sc.nextLine());

        System.out.print("Enter Hotel Email (@gmail.com): ");
        reservation.setEmail(sc.nextLine());

        // Read Room data
        System.out.print("Enter Room Number: ");
        reservation.setRoomNumber(sc.nextLine());

        System.out.print("Enter Room Type: ");
        reservation.setRoomType(sc.nextLine());

        System.out.print("Enter Price Per Night: ");
        reservation.setPricePerNight(sc.nextDouble());
        sc.nextLine(); // clear buffer

        // Read Customer data
        System.out.print("Enter Customer Name: ");
        reservation.setCustomerName(sc.nextLine());

        System.out.print("Enter Customer Email (@gmail.com): ");
        reservation.setCustomerEmail(sc.nextLine());

        System.out.print("Enter Customer Contact (10 digits): ");
        reservation.setContactNumber(sc.nextLine());

        // Read Booking data
        System.out.print("Enter Booking Date (YYYY-MM-DD): ");
        reservation.setBookingDate(LocalDate.parse(sc.nextLine()));

        System.out.print("Enter Check-in Date (YYYY-MM-DD): ");
        reservation.setCheckInDate(LocalDate.parse(sc.nextLine()));

        System.out.print("Enter Check-out Date (YYYY-MM-DD): ");
        reservation.setCheckOutDate(LocalDate.parse(sc.nextLine()));

        // Read Service data
        System.out.print("Enter Service Name: ");
        reservation.setServiceName(sc.nextLine());

        System.out.print("Enter Service Cost: ");
        reservation.setServiceCost(sc.nextDouble());
        sc.nextLine(); // clear buffer

        // Read Payment data
        System.out.print("Enter Payment Method (Card/Cash): ");
        reservation.setPaymentMethod(sc.nextLine());

        System.out.print("Enter Payment Date (YYYY-MM-DD): ");
        reservation.setPaymentDate(LocalDate.parse(sc.nextLine()));

        // Read Bill data
        System.out.print("Enter Room Charge: ");
        reservation.setRoomCharge(sc.nextDouble());

        System.out.print("Enter Service Charge: ");
        reservation.setServiceCharge(sc.nextDouble());
        sc.nextLine(); // clear buffer

        // Read Feedback data
        System.out.print("Enter Rating (1-5): ");
        reservation.setRating(sc.nextInt());
        sc.nextLine(); // clear buffer

        System.out.print("Enter Comments: ");
        reservation.setComments(sc.nextLine());


        // Display the complete reservation
        reservation.displayReservationRecord();

        sc.close();
    }
}