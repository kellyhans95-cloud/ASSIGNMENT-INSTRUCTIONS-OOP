package ID_27265.q8;

import java.util.Scanner;

public class Library extends Entity {
    private String libraryName;
    private String location;
    private String phoneNumber;
    Scanner sc=new Scanner(System.in);



    public Library(int id, String createdDate, String updatedDate,
                   String libraryName, String location, String phoneNumber) throws LibraryDataException {
        super(id, java.time.LocalDate.parse(createdDate), java.time.LocalDate.parse(updatedDate));
        this.sc = new Scanner(System.in);

        if (libraryName == null || libraryName.trim().isEmpty()) {
            throw new LibraryDataException("Library name cannot be empty");
        }
        if (location == null || location.trim().isEmpty()) {
            throw new LibraryDataException("Location cannot be empty");
        }
        if (!isValidPhoneNumber(phoneNumber)) {
            throw new LibraryDataException("Invalid phone number format");
        }

        this.libraryName = libraryName;
        this.location = location;
        this.phoneNumber = phoneNumber;
    }

    public Library() {

    }

    private boolean isValidPhoneNumber(String phone) {
        return phone != null && phone.matches("^[0-9]{10}$");
    }

    public String getLibraryName() { return libraryName; }

    public void setLibraryName(String libraryName) {
        while (libraryName == null || libraryName.trim().isEmpty()) {
            System.out.print("Library name cannot be empty. Please enter library name again: ");
            libraryName = sc.nextLine();
        }
        this.libraryName = libraryName;
    }

    public String getLocation() { return location; }

    public void setLocation(String location) {
        while (location == null || location.trim().isEmpty()) {
            System.out.print("Location cannot be empty. Please enter location again: ");
            location = sc.nextLine();
        }
        this.location = location;
    }

    public String getPhoneNumber() { return phoneNumber; }

    public void setPhoneNumber(String phoneNumber) {
        while (!isValidPhoneNumber(phoneNumber)) {
            System.out.print("Phone number must be 10 digits. Please enter phone number again: ");
            phoneNumber = sc.nextLine();
        }
        this.phoneNumber = phoneNumber;
    }

}