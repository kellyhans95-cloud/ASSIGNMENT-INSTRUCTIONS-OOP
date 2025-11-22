package ID_27265.q7;

import java.time.LocalDate;
import java.util.Scanner;

public class Agreement extends Buyer {
    private LocalDate agreementDate;
    private String terms;
    Scanner sc;

    public Agreement(int id, String createdDate, String updatedDate,
                     String agencyName, String location, String phoneNumber,
                     String agentName, String email, String licenseNumber,
                     String propertyCode, String propertyType, double price,
                     String sellerName, String contactNumber,
                     String buyerName, String buyerEmail,
                     LocalDate agreementDate, String terms) throws RealEstateDataException {
        super(id, createdDate, updatedDate, agencyName, location, phoneNumber, agentName, email, licenseNumber, propertyCode, propertyType, price, sellerName, contactNumber, buyerName, email);
        this.sc = new Scanner(System.in);

        if (agreementDate == null) {
            throw new RealEstateDataException("Agreement date cannot be null");
        }
        if (terms == null || terms.trim().isEmpty()) {
            throw new RealEstateDataException("Terms cannot be empty");
        }

        this.agreementDate = agreementDate;
        this.terms = terms;
    }

    public Agreement() {
        super();
    }

    public LocalDate getAgreementDate() { return agreementDate; }

    public void setAgreementDate(LocalDate agreementDate) {
        while (agreementDate == null) {
            System.out.print("Agreement date cannot be null. Please enter agreement date (YYYY-MM-DD): ");
            String input = sc.nextLine();
            try {
                agreementDate = LocalDate.parse(input);
            } catch (Exception e) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            }
        }
        this.agreementDate = agreementDate;
    }

    public String getTerms() { return terms; }

    public void setTerms(String terms) {
        while (terms == null || terms.trim().isEmpty()) {
            System.out.print("Terms cannot be empty. Please enter terms again: ");
            terms = sc.nextLine();
        }
        this.terms = terms;
    }
}