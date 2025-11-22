package ID_27265.q7;

import java.util.Scanner;

public class Seller extends Property {
    private String sellerName;
    private String contactNumber;
    Scanner sc;

    public Seller(int id, String createdDate, String updatedDate,
                  String agencyName, String location, String phoneNumber,
                  String agentName, String email, String licenseNumber,
                  String propertyCode, String propertyType, double price,
                  String sellerName, String contactNumber) throws RealEstateDataException {
        super(id, createdDate, updatedDate, agencyName, location, phoneNumber, agentName, email, licenseNumber, propertyCode, propertyType, price);
        this.sc = new Scanner(System.in);

        if (sellerName == null || sellerName.trim().isEmpty()) {
            throw new RealEstateDataException("Seller name cannot be empty");
        }
        if (contactNumber == null || contactNumber.trim().isEmpty()) {
            throw new RealEstateDataException("Contact number cannot be empty");
        }

        this.sellerName = sellerName;
        this.contactNumber = contactNumber;
    }

    public Seller() {
        super();
    }

    public String getSellerName() { return sellerName; }

    public void setSellerName(String sellerName) {
        while (sellerName == null || sellerName.trim().isEmpty()) {
            System.out.print("Seller name cannot be empty. Please enter seller name again: ");
            sellerName = sc.nextLine();
        }
        this.sellerName = sellerName;
    }

    public String getContactNumber() { return contactNumber; }

    public void setContactNumber(String contactNumber) {
        while (contactNumber == null || contactNumber.trim().isEmpty()) {
            System.out.print("Contact number cannot be empty. Please enter contact number again: ");
            contactNumber = sc.nextLine();
        }
        this.contactNumber = contactNumber;
    }
}