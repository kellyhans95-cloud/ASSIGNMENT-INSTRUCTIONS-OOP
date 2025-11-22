package ID_27265.q4;

import java.util.Scanner;

public class Feedback extends Bill {
    private int rating;
    private String comments;

    public Feedback(int id, String createdDate, String updatedDate,
                    String hotelName, String address, String phoneNumber, String email,
                    String roomNumber, String roomType, double pricePerNight,
                    String customerName, String customerEmail, String contactNumber,
                    java.time.LocalDate bookingDate, java.time.LocalDate checkInDate, java.time.LocalDate checkOutDate,
                    String serviceName, double serviceCost,
                    String paymentMethod, java.time.LocalDate paymentDate,
                    double roomCharge, double serviceCharge,
                    int rating, String comments) throws HotelDataException {
        super(id, createdDate, updatedDate, hotelName, address, phoneNumber, email, roomNumber, roomType, pricePerNight, customerName, customerEmail, contactNumber, bookingDate, checkInDate, checkOutDate, serviceName, serviceCost, paymentMethod, paymentDate, roomCharge, serviceCharge);
        this.sc = new Scanner(System.in);

        // Validate and set feedback attributes
        if (rating < 1 || rating > 5) {
            throw new HotelDataException("Rating must be between 1 and 5");
        }
        if (comments == null) {
            throw new HotelDataException("Comments cannot be null");
        }

        this.rating = rating;
        this.comments = comments;
    }

    public Feedback() {
        super();
    }

    // Getters and setters with validation
    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        while (rating < 1 || rating > 5) {
            System.out.print("Rating must be between 1 and 5. Please enter rating again: ");
            rating = sc.nextInt();
            sc.nextLine(); // Clear the buffer
        }
        this.rating = rating;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        while (comments == null) {
            System.out.print("Comments cannot be null. Please enter comments again: ");
            comments = sc.nextLine();
        }
        this.comments = comments;
    }

    // Display feedback information
    public void displayFeedback() {
        System.out.println("\n=== FEEDBACK ===");
        System.out.println("Rating: " + rating + "/5");
        System.out.println("Comments: " + comments);
        System.out.println("================");
    }

    // Method to get rating description
    public String getRatingDescription() {
        return switch (rating) {
            case 1 -> "Very Poor";
            case 2 -> "Poor";
            case 3 -> "Average";
            case 4 -> "Good";
            case 5 -> "Excellent";
            default -> "Unknown";
        };
    }
}