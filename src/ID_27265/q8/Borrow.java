package ID_27265.q8;

import java.time.LocalDate;
import java.util.Scanner;

public class Borrow extends Member {
    private LocalDate borrowDate;
    private LocalDate returnDate;
    Scanner sc=new Scanner(System.in);

    public Borrow(int id, String createdDate, String updatedDate,
                  String libraryName, String location, String phoneNumber,
                  String sectionName, String sectionCode,
                  String title, String author, String ISBN,
                  String memberName, int memberId, String contactNumber,
                  LocalDate borrowDate, LocalDate returnDate) throws LibraryDataException {
        super(id, createdDate, updatedDate, libraryName, location, phoneNumber, sectionName, sectionCode, title, author, ISBN, memberName, memberId, contactNumber);
        this.sc = new Scanner(System.in);

        if (borrowDate == null) {
            throw new LibraryDataException("Borrow date cannot be null");
        }
        if (returnDate == null) {
            throw new LibraryDataException("Return date cannot be null");
        }
        if (returnDate.isBefore(borrowDate)) {
            throw new LibraryDataException("Return date cannot be before borrow date");
        }

        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
    }

    public Borrow() {
        super();
    }

    public LocalDate getBorrowDate() { return borrowDate; }

    public void setBorrowDate(LocalDate borrowDate) {
        while (borrowDate == null) {
            System.out.print("Borrow date cannot be null. Please enter borrow date (YYYY-MM-DD): ");
            String input = sc.nextLine();
            try {
                borrowDate = LocalDate.parse(input);
            } catch (Exception e) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            }
        }
        this.borrowDate = borrowDate;
    }

    public LocalDate getReturnDate() { return returnDate; }

    public void setReturnDate(LocalDate returnDate) {
        while (returnDate == null || (borrowDate != null && returnDate.isBefore(borrowDate))) {
            if (returnDate == null) {
                System.out.print("Return date cannot be null. Please enter return date (YYYY-MM-DD): ");
            } else {
                System.out.print("Return date cannot be before borrow date. Please enter return date again (YYYY-MM-DD): ");
            }
            String input = sc.nextLine();
            try {
                returnDate = LocalDate.parse(input);
            } catch (Exception e) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            }
        }
        this.returnDate = returnDate;
    }
}