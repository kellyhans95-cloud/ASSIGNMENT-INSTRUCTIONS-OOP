package ID_27265.q8;

import java.time.LocalDate;
import java.util.Scanner;

public class Payment extends Fine {
    private LocalDate paymentDate;
    private String paymentMode;
    Scanner sc=new Scanner(System.in);

    public Payment(int id, String createdDate, String updatedDate,
                   String libraryName, String location, String phoneNumber,
                   String sectionName, String sectionCode,
                   String title, String author, String ISBN,
                   String memberName, int memberId, String contactNumber,
                   LocalDate borrowDate, LocalDate returnDate,
                   double fineAmount, int daysLate,
                   LocalDate paymentDate, String paymentMode) throws LibraryDataException {
        super(id, createdDate, updatedDate, libraryName, location, phoneNumber, sectionName, sectionCode, title, author, ISBN, memberName, memberId, contactNumber, borrowDate, returnDate, fineAmount, daysLate);
        this.sc = new Scanner(System.in);

        if (paymentDate == null) {
            throw new LibraryDataException("Payment date cannot be null");
        }
        if (paymentMode == null || paymentMode.trim().isEmpty()) {
            throw new LibraryDataException("Payment mode cannot be empty");
        }

        this.paymentDate = paymentDate;
        this.paymentMode = paymentMode;
    }

    public Payment() {
        super();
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

    public String getPaymentMode() { return paymentMode; }

    public void setPaymentMode(String paymentMode) {
        while (paymentMode == null || paymentMode.trim().isEmpty()) {
            System.out.print("Payment mode cannot be empty. Please enter payment mode again: ");
            paymentMode = sc.nextLine();
        }
        this.paymentMode = paymentMode;
    }
}