package ID_27265.q8;

import ID_27265.q3.Entity;

import java.time.LocalDate;

public class LibraryRecord extends Record {
    public LibraryRecord(int id, String createdDate, String updatedDate,
                         String libraryName, String location, String phoneNumber,
                         String sectionName, String sectionCode,
                         String title, String author, String ISBN,
                         String memberName, int memberId, String contactNumber,
                         LocalDate borrowDate, LocalDate returnDate,
                         double fineAmount, int daysLate,
                         LocalDate paymentDate, String paymentMode) throws LibraryDataException {
        super(id, createdDate, updatedDate, libraryName, location, phoneNumber, sectionName, sectionCode, title, author, ISBN, memberName, memberId, contactNumber, borrowDate, returnDate, fineAmount, daysLate, paymentDate, paymentMode);
    }

    public LibraryRecord() {
        super();
    }

    // Override calculateFine method
    @Override
    public double calculateFine() {
        return getFineAmount() * getDaysLate();
    }

    // Display library record
    public void displayLibraryRecord() {
        System.out.println("\n=== LIBRARY RECORD ===");
        System.out.println("Library: " + getLibraryName() + " - " + getLocation());
        System.out.println("Section: " + getSectionName() + " (" + getSectionCode() + ")");
        System.out.println("Book: " + getTitle() + " by " + getAuthor());
        System.out.println("ISBN: " + getISBN());
        System.out.println("Member: " + getMemberName() + " (ID: " + getMemberId() + ")");
        System.out.println("Borrow Period: " + getBorrowDate() + " to " + getReturnDate());
        System.out.println("Fine Details:");
        System.out.println("  Daily Fine: $" + getFineAmount());
        System.out.println("  Days Late: " + getDaysLate());
        System.out.println("  Total Fine: $" + calculateFine());
        System.out.println("Payment: " + getPaymentMode() + " on " + getPaymentDate());
        System.out.println("======================");
        System.out.println("===           ID: "+new Entity().getId(27265)+"         ===");
    }
}