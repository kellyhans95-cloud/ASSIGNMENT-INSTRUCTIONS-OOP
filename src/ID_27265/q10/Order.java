package ID_27265.q10;

import java.time.LocalDate;
import java.util.Scanner;

public class Order extends Customer {
    private LocalDate orderDate;
    private String orderId;
    Scanner sc=new Scanner(System.in);

    public Order(int id, String createdDate, String updatedDate,
                 String storeName, String address, String email,
                 String categoryName, String categoryCode,
                 String productName, String productCode, double price,
                 String customerName, String contactNumber, String customerAddress,
                 LocalDate orderDate, String orderId) throws ShoppingDataException {
        super(id, createdDate, updatedDate, storeName, address, email, categoryName, categoryCode, productName, productCode, price, customerName, contactNumber, customerAddress);
        this.sc = new Scanner(System.in);

        if (orderDate == null) {
            throw new ShoppingDataException("Order date cannot be null");
        }
        if (orderId == null || orderId.trim().isEmpty()) {
            throw new ShoppingDataException("Order ID cannot be empty");
        }

        this.orderDate = orderDate;
        this.orderId = orderId;
    }

    public Order() {
        super();
    }

    public LocalDate getOrderDate() { return orderDate; }

    public void setOrderDate(LocalDate orderDate) {
        while (orderDate == null) {
            System.out.print("Order date cannot be null. Please enter order date (YYYY-MM-DD): ");
            String input = sc.nextLine();
            try {
                orderDate = LocalDate.parse(input);
            } catch (Exception e) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            }
        }
        this.orderDate = orderDate;
    }

    public String getOrderId() { return orderId; }

    public void setOrderId(String orderId) {
        while (orderId == null || orderId.trim().isEmpty()) {
            System.out.print("Order ID cannot be empty. Please enter order ID again: ");
            orderId = sc.nextLine();
        }
        this.orderId = orderId;
    }
}