package ID_27265.q7;

import java.time.LocalDate;
import java.util.Scanner;

public class Payment extends Agreement {
    private double paymentAmount;
    private LocalDate paymentDate;
    Scanner sc=new Scanner(System.in);

    public Payment(int id, String createdDate, String updatedDate,
                   String agencyName, String location, String phoneNumber,
                   String agentName, String email, String licenseNumber,
                   String propertyCode, String propertyType, double price,
                   String sellerName, String contactNumber,
                   String buyerName, String buyerEmail,
                   LocalDate agreementDate, String terms,
                   double paymentAmount, LocalDate paymentDate) throws RealEstateDataException {
        super(id, createdDate, updatedDate, agencyName, location, phoneNumber, agentName, email, licenseNumber, propertyCode, propertyType, price, sellerName, contactNumber, buyerName, email, agreementDate, terms);
        this.sc = new Scanner(System.in);

        if (paymentAmount <= 0) {
            throw new RealEstateDataException("Payment amount must be greater than 0");
        }
        if (paymentDate == null) {
            throw new RealEstateDataException("Payment date cannot be null");
        }

        this.paymentAmount = paymentAmount;
        this.paymentDate = paymentDate;
    }

    public Payment() {
        super();
    }

    public double getPaymentAmount() { return paymentAmount; }

    public void setPaymentAmount(double paymentAmount) {
        while (true) {
            try {
                if (paymentAmount <= 0) {
                    System.out.print("Payment amount must be greater than 0. Please enter payment amount again: ");
                    paymentAmount = Double.parseDouble(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for payment amount: ");
            }
        }
        this.paymentAmount = paymentAmount;
    }

    public LocalDate getPaymentDate() { return paymentDate; }

    public void setPaymentDate(LocalDate paymentDate) {
        while (paymentDate == null) {
            System.out.print("Payment date cannot be null. Please enter payment date (YYYY-MM-DD): ");
            String input = sc.nextLine();
            try {
                paymentDate = LocalDate.parse(input);
            } catch (Exception e) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            }
        }
        this.paymentDate = paymentDate;
    }
}