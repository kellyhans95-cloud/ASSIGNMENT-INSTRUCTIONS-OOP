package ID_27265.q7;

import java.util.Scanner;

public class Property extends Agent {
    private String propertyCode;
    private String propertyType;
    private double price;
    Scanner sc;

    public Property(int id, String createdDate, String updatedDate,
                    String agencyName, String location, String phoneNumber,
                    String agentName, String email, String licenseNumber,
                    String propertyCode, String propertyType, double price) throws RealEstateDataException {
        super(id, createdDate, updatedDate, agencyName, location, phoneNumber, agentName, email, licenseNumber);
        this.sc = new Scanner(System.in);

        if (propertyCode == null || propertyCode.trim().isEmpty()) {
            throw new RealEstateDataException("Property code cannot be empty");
        }
        if (propertyType == null || propertyType.trim().isEmpty()) {
            throw new RealEstateDataException("Property type cannot be empty");
        }
        if (price <= 0) {
            throw new RealEstateDataException("Price must be greater than 0");
        }

        this.propertyCode = propertyCode;
        this.propertyType = propertyType;
        this.price = price;
    }

    public Property() {
        super();
    }

    public String getPropertyCode() { return propertyCode; }

    public void setPropertyCode(String propertyCode) {
        while (propertyCode == null || propertyCode.trim().isEmpty()) {
            System.out.print("Property code cannot be empty. Please enter property code again: ");
            propertyCode = sc.nextLine();
        }
        this.propertyCode = propertyCode;
    }

    public String getPropertyType() { return propertyType; }

    public void setPropertyType(String propertyType) {
        while (propertyType == null || propertyType.trim().isEmpty()) {
            System.out.print("Property type cannot be empty. Please enter property type again: ");
            propertyType = sc.nextLine();
        }
        this.propertyType = propertyType;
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