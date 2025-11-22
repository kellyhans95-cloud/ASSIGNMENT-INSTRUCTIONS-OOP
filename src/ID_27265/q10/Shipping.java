package ID_27265.q10;

import java.time.LocalDate;
import java.util.Scanner;

public class Shipping extends Payment {
    private String shippingAddress;
    private double shippingCost;
    Scanner sc=new Scanner(System.in);

    public Shipping(int id, String createdDate, String updatedDate,
                    String storeName, String address, String email,
                    String categoryName, String categoryCode,
                    String productName, String productCode, double price,
                    String customerName, String contactNumber, String customerAddress,
                    LocalDate orderDate, String orderId,
                    String paymentMethod, String paymentStatus,
                    String shippingAddress, double shippingCost) throws ShoppingDataException {
        super(id, createdDate, updatedDate, storeName, address, email, categoryName, categoryCode, productName, productCode, price, customerName, contactNumber, customerAddress, orderDate, orderId, paymentMethod, paymentStatus);
        this.sc = new Scanner(System.in);

        if (shippingAddress == null || shippingAddress.trim().isEmpty()) {
            throw new ShoppingDataException("Shipping address cannot be empty");
        }
        if (shippingCost < 0) {
            throw new ShoppingDataException("Shipping cost cannot be negative");
        }

        this.shippingAddress = shippingAddress;
        this.shippingCost = shippingCost;
    }

    public Shipping() {
        super();
    }

    public String getShippingAddress() { return shippingAddress; }

    public void setShippingAddress(String shippingAddress) {
        while (shippingAddress == null || shippingAddress.trim().isEmpty()) {
            System.out.print("Shipping address cannot be empty. Please enter shipping address again: ");
            shippingAddress = sc.nextLine();
        }
        this.shippingAddress = shippingAddress;
    }

    public double getShippingCost() { return shippingCost; }

    public void setShippingCost(double shippingCost) {
        while (true) {
            try {
                if (shippingCost < 0) {
                    System.out.print("Shipping cost cannot be negative. Please enter shipping cost again: ");
                    shippingCost = Double.parseDouble(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for shipping cost: ");
            }
        }
        this.shippingCost = shippingCost;
    }
}