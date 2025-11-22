package ID_27265.q10;

import ID_27265.q3.Entity;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        OrderRecord record = new OrderRecord();

        System.out.println("== ONLINE SHOPPING SYSTEM ==");
        System.out.println("===           ID: "+new Entity().getId(27265)+"         ===");

        // Read Store data
        System.out.print("Enter Store Name: ");
        record.setStoreName(sc.nextLine());

        System.out.print("Enter Store Address: ");
        record.setAddress(sc.nextLine());

        System.out.print("Enter Store Email: ");
        record.setEmail(sc.nextLine());

        // Read Category data
        System.out.print("Enter Category Name: ");
        record.setCategoryName(sc.nextLine());

        System.out.print("Enter Category Code (min 3 chars): ");
        record.setCategoryCode(sc.nextLine());

        // Read Product data
        System.out.print("Enter Product Name: ");
        record.setProductName(sc.nextLine());

        System.out.print("Enter Product Code: ");
        record.setProductCode(sc.nextLine());

        System.out.print("Enter Price: ");
        record.setPrice(sc.nextDouble());
        sc.nextLine();

        // Read Customer data
        System.out.print("Enter Customer Name: ");
        record.setCustomerName(sc.nextLine());

        System.out.print("Enter Contact Number: ");
        record.setContactNumber(sc.nextLine());

        System.out.print("Enter Customer Address: ");
        record.setCustomerAddress(sc.nextLine());

        // Read Order data
        System.out.print("Enter Order Date (YYYY-MM-DD): ");
        record.setOrderDate(java.time.LocalDate.parse(sc.nextLine()));

        System.out.print("Enter Order ID: ");
        record.setOrderId(sc.nextLine());

        // Read Payment data
        System.out.print("Enter Payment Method: ");
        record.setPaymentMethod(sc.nextLine());

        System.out.print("Enter Payment Status: ");
        record.setPaymentStatus(sc.nextLine());

        // Read Shipping data
        System.out.print("Enter Shipping Address: ");
        record.setShippingAddress(sc.nextLine());

        System.out.print("Enter Shipping Cost: ");
        record.setShippingCost(sc.nextDouble());
        sc.nextLine();

        // Display order record
        System.out.println("\n" + "=".repeat(40));
        record.displayOrderRecord();

        sc.close();
    }
}