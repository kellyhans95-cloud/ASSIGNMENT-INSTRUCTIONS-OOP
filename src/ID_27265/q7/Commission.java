package ID_27265.q7;

import java.time.LocalDate;
import java.util.Scanner;

public class Commission extends Payment {
    private double commissionRate;
    private double commissionAmount;
    Scanner sc;

    public Commission(int id, String createdDate, String updatedDate,
                      String agencyName, String location, String phoneNumber,
                      String agentName, String email, String licenseNumber,
                      String propertyCode, String propertyType, double price,
                      String sellerName, String contactNumber,
                      String buyerName, String buyerEmail,
                      LocalDate agreementDate, String terms,
                      double paymentAmount, LocalDate paymentDate,
                      double commissionRate) throws RealEstateDataException {
        super(id, createdDate, updatedDate, agencyName, location, phoneNumber, agentName, email, licenseNumber, propertyCode, propertyType, price, sellerName, contactNumber, buyerName, email, agreementDate, terms, paymentAmount, paymentDate);
        this.sc = new Scanner(System.in);

        if (commissionRate < 0) {
            throw new RealEstateDataException("Commission rate cannot be negative");
        }

        this.commissionRate = commissionRate;
        this.commissionAmount = calculateCommission();
    }

    public Commission() {
        super();
    }

    public double calculateCommission() {
        return (getPrice() * commissionRate) / 100;
    }

    public double getCommissionRate() { return commissionRate; }

    public void setCommissionRate(double commissionRate) {
        while (true) {
            try {
                if (commissionRate < 0) {
                    System.out.print("Commission rate cannot be negative. Please enter commission rate again: ");
                    commissionRate = Double.parseDouble(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for commission rate: ");
            }
        }
        this.commissionRate = commissionRate;
        this.commissionAmount = calculateCommission();
    }

    public double getCommissionAmount() { return commissionAmount; }
}