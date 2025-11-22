package ID_27265.q8;

import java.time.LocalDate;
import java.util.Scanner;

public class Fine extends Borrow {
    private double fineAmount;
    private int daysLate;
    Scanner sc=new Scanner(System.in);

    public Fine(int id, String createdDate, String updatedDate,
                String libraryName, String location, String phoneNumber,
                String sectionName, String sectionCode,
                String title, String author, String ISBN,
                String memberName, int memberId, String contactNumber,
                LocalDate borrowDate, LocalDate returnDate,
                double fineAmount, int daysLate) throws LibraryDataException {
        super(id, createdDate, updatedDate, libraryName, location, phoneNumber, sectionName, sectionCode, title, author, ISBN, memberName, memberId, contactNumber, borrowDate, returnDate);
        this.sc = new Scanner(System.in);

        if (fineAmount < 0) {
            throw new LibraryDataException("Fine amount cannot be negative");
        }
        if (daysLate < 0) {
            throw new LibraryDataException("Days late cannot be negative");
        }

        this.fineAmount = fineAmount;
        this.daysLate = daysLate;
    }

    public Fine() {
        super();
    }

    public double getFineAmount() { return fineAmount; }

    public void setFineAmount(double fineAmount) {
        while (true) {
            try {
                if (fineAmount < 0) {
                    System.out.print("Fine amount cannot be negative. Please enter fine amount again: ");
                    fineAmount = Double.parseDouble(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for fine amount: ");
            }
        }
        this.fineAmount = fineAmount;
    }

    public int getDaysLate() { return daysLate; }

    public void setDaysLate(int daysLate) {
        while (true) {
            try {
                if (daysLate < 0) {
                    System.out.print("Days late cannot be negative. Please enter days late again: ");
                    daysLate = Integer.parseInt(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for days late: ");
            }
        }
        this.daysLate = daysLate;
    }
}