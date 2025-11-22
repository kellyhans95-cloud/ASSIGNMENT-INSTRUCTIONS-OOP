package ID_27265.q10;

import java.time.LocalDate;
import java.util.Scanner;

public class Invoice extends Shipping {
    private double totalAmount;
    Scanner sc=new Scanner(System.in);

    public Invoice(int id, String createdDate, String updatedDate,
                   String storeName, String address, String email,
                   String categoryName, String categoryCode,
                   String productName, String productCode, double price,
                   String customerName, String contactNumber, String customerAddress,
                   LocalDate orderDate, String orderId,
                   String paymentMethod, String paymentStatus,
                   String shippingAddress, double shippingCost) throws ShoppingDataException {
        super(id, createdDate, updatedDate, storeName, address, email, categoryName, categoryCode, productName, productCode, price, customerName, contactNumber, customerAddress, orderDate, orderId, paymentMethod, paymentStatus, shippingAddress, shippingCost);
        this.sc = new Scanner(System.in);

        this.totalAmount = calculateTotalAmount();

        if (totalAmount <= 0) {
            throw new ShoppingDataException("Total amount must be greater than 0");
        }
    }

    public Invoice() {
        super();
    }

    public double calculateTotalAmount() {
        return getPrice() + getShippingCost();
    }

    public double getTotalAmount() { return totalAmount; }

    public void setTotalAmount(double totalAmount) {
        while (true) {
            try {
                if (totalAmount <= 0) {
                    System.out.print("Total amount must be greater than 0. Please enter total amount again: ");
                    totalAmount = Double.parseDouble(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for total amount: ");
            }
        }
        this.totalAmount = totalAmount;
    }
}