package ID_27265.q7;

import ID_27265.q3.Entity;

import java.time.LocalDate;

public class RealEstateRecord extends Commission {
    public RealEstateRecord(int id, String createdDate, String updatedDate,
                            String agencyName, String location, String phoneNumber,
                            String agentName, String email, String licenseNumber,
                            String propertyCode, String propertyType, double price,
                            String sellerName, String contactNumber,
                            String buyerName, String buyerEmail,
                            LocalDate agreementDate, String terms,
                            double paymentAmount, LocalDate paymentDate,
                            double commissionRate) throws RealEstateDataException {
        super(id, createdDate, updatedDate, agencyName, location, phoneNumber, agentName, email, licenseNumber, propertyCode, propertyType, price, sellerName, contactNumber, buyerName, email, agreementDate, terms, paymentAmount, paymentDate, commissionRate);
    }

    public RealEstateRecord() {
        super();
    }

    // Override calculateCommission method
    @Override
    public double calculateCommission() {
        return (getPrice() * getCommissionRate()) / 100;
    }

    // Display real estate record
    public void displayRealEstateRecord() {
        System.out.println("\n=== REAL ESTATE RECORD ===");
        System.out.println("Agency: " + getAgencyName() + " - " + getLocation());
        System.out.println("Agent: " + getAgentName() + " (" + getLicenseNumber() + ")");
        System.out.println("Property: " + getPropertyCode() + " - " + getPropertyType());
        System.out.println("Price: $" + getPrice());
        System.out.println("Seller: " + getSellerName() + " - " + getContactNumber());
        System.out.println("Buyer: " + getBuyerName() + " - " + getEmail());
        System.out.println("Agreement Date: " + getAgreementDate());
        System.out.println("Payment: $" + getPaymentAmount() + " on " + getPaymentDate());
        System.out.println("Commission Rate: " + getCommissionRate() + "%");
        System.out.println("Commission Amount: $" + calculateCommission());
        System.out.println("===========================");
        System.out.println("===           ID: "+new Entity().getId(27265)+"         ===");
    }
}