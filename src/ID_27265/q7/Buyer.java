package ID_27265.q7;

import java.util.Scanner;

public class Buyer extends Seller {
    private String buyerName;
    private String buyerEmail;
    Scanner sc;

    public Buyer(int id, String createdDate, String updatedDate,
                 String agencyName, String location, String phoneNumber,
                 String agentName, String email, String licenseNumber,
                 String propertyCode, String propertyType, double price,
                 String sellerName, String contactNumber,
                 String buyerName, String BuyerEmail) throws RealEstateDataException {
        super(id, createdDate, updatedDate, agencyName, location, phoneNumber, agentName, email, licenseNumber, propertyCode, propertyType, price, sellerName, contactNumber);
        this.sc = new Scanner(System.in);

        if (buyerName == null || buyerName.trim().isEmpty()) {
            throw new RealEstateDataException("Buyer name cannot be empty");
        }
        if (!isValidEmail(email)) {
            throw new RealEstateDataException("Invalid email format");
        }

        this.buyerName = buyerName;
        this.buyerEmail = email;
    }

    public Buyer() {
        super();
    }

    private boolean isValidEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }

    public String getBuyerName() { return buyerName; }

    public void setBuyerName(String buyerName) {
        while (buyerName == null || buyerName.trim().isEmpty()) {
            System.out.print("Buyer name cannot be empty. Please enter buyer name again: ");
            buyerName = sc.nextLine();
        }
        this.buyerName = buyerName;
    }

    public String getEmail() { return buyerEmail; }

    public void setEmail(String email) {
        while (!isValidEmail(email)) {
            System.out.print("Invalid email format. Please enter email again: ");
            email = sc.nextLine();
        }
        this.buyerEmail = email;
    }
}