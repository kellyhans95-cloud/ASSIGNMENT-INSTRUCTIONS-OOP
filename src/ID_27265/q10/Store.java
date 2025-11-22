package ID_27265.q10;

import java.util.Scanner;

public class Store extends Entity {
    private String storeName;
    private String address;
    private String email;
    Scanner sc=new Scanner(System.in);

    public Store(int id, String createdDate, String updatedDate,
                 String storeName, String address, String email) throws ShoppingDataException {
        super(id, java.time.LocalDate.parse(createdDate), java.time.LocalDate.parse(updatedDate));
        this.sc = new Scanner(System.in);

        if (storeName == null || storeName.trim().isEmpty()) {
            throw new ShoppingDataException("Store name cannot be empty");
        }
        if (address == null || address.trim().isEmpty()) {
            throw new ShoppingDataException("Address cannot be empty");
        }
        if (!isValidEmail(email)) {
            throw new ShoppingDataException("Invalid email format");
        }

        this.storeName = storeName;
        this.address = address;
        this.email = email;
    }

    public Store() {
        super();
    }

    private boolean isValidEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }

    public String getStoreName() { return storeName; }

    public void setStoreName(String storeName) {
        while (storeName == null || storeName.trim().isEmpty()) {
            System.out.print("Store name cannot be empty. Please enter store name again: ");
            storeName = sc.nextLine();
        }
        this.storeName = storeName;
    }

    public String getAddress() { return address; }

    public void setAddress(String address) {
        while (address == null || address.trim().isEmpty()) {
            System.out.print("Address cannot be empty. Please enter address again: ");
            address = sc.nextLine();
        }
        this.address = address;
    }

    public String getEmail() { return email; }

    public void setEmail(String email) {
        while (!isValidEmail(email)) {
            System.out.print("Invalid email format. Please enter email again: ");
            email = sc.nextLine();
        }
        this.email = email;
    }
}