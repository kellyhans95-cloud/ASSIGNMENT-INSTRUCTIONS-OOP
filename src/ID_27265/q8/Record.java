package ID_27265.q8;

import java.time.LocalDate;
import java.util.Scanner;

public class Record extends Payment {
    private double totalFine;
    Scanner sc;

    public Record(int id, String createdDate, String updatedDate,
                  String libraryName, String location, String phoneNumber,
                  String sectionName, String sectionCode,
                  String title, String author, String ISBN,
                  String memberName, int memberId, String contactNumber,
                  LocalDate borrowDate, LocalDate returnDate,
                  double fineAmount, int daysLate,
                  LocalDate paymentDate, String paymentMode) throws LibraryDataException {
        super(id, createdDate, updatedDate, libraryName, location, phoneNumber, sectionName, sectionCode, title, author, ISBN, memberName, memberId, contactNumber, borrowDate, returnDate, fineAmount, daysLate, paymentDate, paymentMode);
        this.sc = new Scanner(System.in);

        this.totalFine = calculateFine();

        if (totalFine <= 0) {
            throw new LibraryDataException("Total fine must be greater than 0");
        }
    }

    public Record() {
        super();
    }

    public double calculateFine() {
        return getFineAmount() * getDaysLate();
    }

    public double getTotalFine() { return totalFine; }

    public void setTotalFine(double totalFine) {
        while (true) {
            try {
                if (totalFine <= 0) {
                    System.out.print("Total fine must be greater than 0. Please enter total fine again: ");
                    totalFine = Double.parseDouble(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for total fine: ");
            }
        }
        this.totalFine = totalFine;
    }
}