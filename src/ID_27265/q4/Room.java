package ID_27265.q4;

import java.util.Scanner;

public class Room extends Hotel {
    private String roomNumber;
    private String roomType;
    private double pricePerNight;


    public Room(int id, String createdDate, String updatedDate,
                String hotelName, String address, String phoneNumber, String email,
                String roomNumber, String roomType, double pricePerNight) throws HotelDataException {
        super(id, createdDate, updatedDate, hotelName, address, phoneNumber, email);
        this.sc = new Scanner(System.in);

        // Validate and set room attributes
        if (roomNumber == null || roomNumber.trim().isEmpty()) {
            throw new HotelDataException("Room number cannot be empty");
        }
        if (roomType == null || roomType.trim().isEmpty()) {
            throw new HotelDataException("Room type cannot be empty");
        }
        if (pricePerNight <= 0) {
            throw new HotelDataException("Price per night must be greater than 0");
        }

        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
    }

    public Room() {

    }

    // Getters and setters with validation
    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        while (roomNumber == null || roomNumber.trim().isEmpty()) {
            System.out.print("Room number cannot be empty. Please enter room number again: ");
            roomNumber = sc.nextLine();
        }
        this.roomNumber = roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        while (roomType == null || roomType.trim().isEmpty()) {
            System.out.print("Room type cannot be empty. Please enter room type again: ");
            roomType = sc.nextLine();
        }
        this.roomType = roomType;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(double pricePerNight) {
        while (pricePerNight <= 0) {
            System.out.print("Price per night must be greater than 0. Please enter price again: ");
            pricePerNight = sc.nextDouble();
            sc.nextLine(); // Clear the buffer
        }
        this.pricePerNight = pricePerNight;
    }
}