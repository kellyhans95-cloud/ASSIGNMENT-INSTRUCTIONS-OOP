package ID_27265.q10;

import ID_27265.q3.Entity;

import java.time.LocalDate;

public class OrderRecord extends Invoice {
    public OrderRecord(int id, String createdDate, String updatedDate,
                       String storeName, String address, String email,
                       String categoryName, String categoryCode,
                       String productName, String productCode, double price,
                       String customerName, String contactNumber, String customerAddress,
                       LocalDate orderDate, String orderId,
                       String paymentMethod, String paymentStatus,
                       String shippingAddress, double shippingCost) throws ShoppingDataException {
        super(id, createdDate, updatedDate, storeName, address, email, categoryName, categoryCode, productName, productCode, price, customerName, contactNumber, customerAddress, orderDate, orderId, paymentMethod, paymentStatus, shippingAddress, shippingCost);
    }

    public OrderRecord() {
        super();
    }

    // Override calculateTotalAmount method
    @Override
    public double calculateTotalAmount() {
        return getPrice() + getShippingCost();
    }

    // Display order record
    public void displayOrderRecord() {
        System.out.println("\n=== ORDER RECORD ===");
        System.out.println("Store: " + getStoreName() + " - " + getAddress());
        System.out.println("Category: " + getCategoryName() + " (" + getCategoryCode() + ")");
        System.out.println("Product: " + getProductName() + " (" + getProductCode() + ")");
        System.out.println("Price: $" + getPrice());
        System.out.println("Customer: " + getCustomerName());
        System.out.println("Contact: " + getContactNumber());
        System.out.println("Customer Address: " + getCustomerAddress());
        System.out.println("Order Date: " + getOrderDate());
        System.out.println("Order ID: " + getOrderId());
        System.out.println("Payment: " + getPaymentMethod() + " - " + getPaymentStatus());
        System.out.println("Shipping Address: " + getShippingAddress());
        System.out.println("Shipping Cost: $" + getShippingCost());
        System.out.println("Total Amount: $" + calculateTotalAmount());
        System.out.println("====================");
        System.out.println("===           ID: "+new Entity().getId(27265)+"         ===");
    }
}