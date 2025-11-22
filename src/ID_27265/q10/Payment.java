package ID_27265.q10;

import java.time.LocalDate;
import java.util.Scanner;

public class Payment extends Order {
    private String paymentMethod;
    private String paymentStatus;
    Scanner sc=new Scanner(System.in);

    public Payment(int id, String createdDate, String updatedDate,
                   String storeName, String address, String email,
                   String categoryName, String categoryCode,
                   String productName, String productCode, double price,
                   String customerName, String contactNumber, String customerAddress,
                   LocalDate orderDate, String orderId,
                   String paymentMethod, String paymentStatus) throws ShoppingDataException {
        super(id, createdDate, updatedDate, storeName, address, email, categoryName, categoryCode, productName, productCode, price, customerName, contactNumber, customerAddress, orderDate, orderId);
        this.sc = new Scanner(System.in);

        if (paymentMethod == null || paymentMethod.trim().isEmpty()) {
            throw new ShoppingDataException("Payment method cannot be empty");
        }
        if (paymentStatus == null || paymentStatus.trim().isEmpty()) {
            throw new ShoppingDataException("Payment status cannot be empty");
        }

        this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;
    }

    public Payment() {
        super();
    }

    public String getPaymentMethod() { return paymentMethod; }

    public void setPaymentMethod(String paymentMethod) {
        while (paymentMethod == null || paymentMethod.trim().isEmpty()) {
            System.out.print("Payment method cannot be empty. Please enter payment method again: ");
            paymentMethod = sc.nextLine();
        }
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentStatus() { return paymentStatus; }

    public void setPaymentStatus(String paymentStatus) {
        while (paymentStatus == null || paymentStatus.trim().isEmpty()) {
            System.out.print("Payment status cannot be empty. Please enter payment status again: ");
            paymentStatus = sc.nextLine();
        }
        this.paymentStatus = paymentStatus;
    }
}