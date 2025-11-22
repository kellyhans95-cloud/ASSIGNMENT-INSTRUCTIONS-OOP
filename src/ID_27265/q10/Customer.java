package ID_27265.q10;

import java.util.Scanner;

public class Customer extends Product {
    private String customerName;
    private String contactNumber;
    private String customerAddress;
    Scanner sc=new Scanner(System.in);

    public Customer(int id, String createdDate, String updatedDate,
                    String storeName, String address, String email,
                    String categoryName, String categoryCode,
                    String productName, String productCode, double price,
                    String customerName, String contactNumber, String customerAddress) throws ShoppingDataException {
        super(id, createdDate, updatedDate, storeName, address, email, categoryName, categoryCode, productName, productCode, price);
        this.sc = new Scanner(System.in);

        if (customerName == null || customerName.trim().isEmpty()) {
            throw new ShoppingDataException("Customer name cannot be empty");
        }
        if (contactNumber == null || contactNumber.trim().isEmpty()) {
            throw new ShoppingDataException("Contact number cannot be empty");
        }
        if (customerAddress == null || customerAddress.trim().isEmpty()) {
            throw new ShoppingDataException("Customer address cannot be empty");
        }

        this.customerName = customerName;
        this.contactNumber = contactNumber;
        this.customerAddress = customerAddress;
    }

    public Customer() {
        super();
    }

    public String getCustomerName() { return customerName; }

    public void setCustomerName(String customerName) {
        while (customerName == null || customerName.trim().isEmpty()) {
            System.out.print("Customer name cannot be empty. Please enter customer name again: ");
            customerName = sc.nextLine();
        }
        this.customerName = customerName;
    }

    public String getContactNumber() { return contactNumber; }

    public void setContactNumber(String contactNumber) {
        while (contactNumber == null || contactNumber.trim().isEmpty()) {
            System.out.print("Contact number cannot be empty. Please enter contact number again: ");
            contactNumber = sc.nextLine();
        }
        this.contactNumber = contactNumber;
    }

    public String getCustomerAddress() { return customerAddress; }

    public void setCustomerAddress(String customerAddress) {
        while (customerAddress == null || customerAddress.trim().isEmpty()) {
            System.out.print("Customer address cannot be empty. Please enter customer address again: ");
            customerAddress = sc.nextLine();
        }
        this.customerAddress = customerAddress;
    }
}