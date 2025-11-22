package ID_27265.q10;

import java.util.Scanner;

public class Product extends Category {
    private String productName;
    private String productCode;
    private double price;
    Scanner sc=new Scanner(System.in);

    public Product(int id, String createdDate, String updatedDate,
                   String storeName, String address, String email,
                   String categoryName, String categoryCode,
                   String productName, String productCode, double price) throws ShoppingDataException {
        super(id, createdDate, updatedDate, storeName, address, email, categoryName, categoryCode);
        this.sc = new Scanner(System.in);

        if (productName == null || productName.trim().isEmpty()) {
            throw new ShoppingDataException("Product name cannot be empty");
        }
        if (productCode == null || productCode.trim().isEmpty()) {
            throw new ShoppingDataException("Product code cannot be empty");
        }
        if (price <= 0) {
            throw new ShoppingDataException("Price must be greater than 0");
        }

        this.productName = productName;
        this.productCode = productCode;
        this.price = price;
    }

    public Product() {
        super();
    }

    public String getProductName() { return productName; }

    public void setProductName(String productName) {
        while (productName == null || productName.trim().isEmpty()) {
            System.out.print("Product name cannot be empty. Please enter product name again: ");
            productName = sc.nextLine();
        }
        this.productName = productName;
    }

    public String getProductCode() { return productCode; }

    public void setProductCode(String productCode) {
        while (productCode == null || productCode.trim().isEmpty()) {
            System.out.print("Product code cannot be empty. Please enter product code again: ");
            productCode = sc.nextLine();
        }
        this.productCode = productCode;
    }

    public double getPrice() { return price; }

    public void setPrice(double price) {
        while (true) {
            try {
                if (price <= 0) {
                    System.out.print("Price must be greater than 0. Please enter price again: ");
                    price = Double.parseDouble(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for price: ");
            }
        }
        this.price = price;
    }
}