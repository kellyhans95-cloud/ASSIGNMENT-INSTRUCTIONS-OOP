package ID_27265.q8;

import ID_27265.q3.Entity;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        LibraryRecord record = new LibraryRecord();

        System.out.println("== LIBRARY MANAGEMENT SYSTEM ==");
        System.out.println("===           ID: "+new Entity().getId(27265)+"         ===");

        // Read Library data
        System.out.print("Enter Library Name: ");
        record.setLibraryName(sc.nextLine());

        System.out.print("Enter Location: ");
        record.setLocation(sc.nextLine());

        System.out.print("Enter Phone Number (10 digits): ");
        record.setPhoneNumber(sc.nextLine());

        // Read Section data
        System.out.print("Enter Section Name: ");
        record.setSectionName(sc.nextLine());

        System.out.print("Enter Section Code (min 3 chars): ");
        record.setSectionCode(sc.nextLine());

        // Read Book data
        System.out.print("Enter Book Title: ");
        record.setTitle(sc.nextLine());

        System.out.print("Enter Author: ");
        record.setAuthor(sc.nextLine());

        System.out.print("Enter ISBN (min 10 chars): ");
        record.setISBN(sc.nextLine());

        // Read Member data
        System.out.print("Enter Member Name: ");
        record.setMemberName(sc.nextLine());

        System.out.print("Enter Member ID: ");
        record.setMemberId(sc.nextInt());
        sc.nextLine();

        System.out.print("Enter Contact Number: ");
        record.setContactNumber(sc.nextLine());

        // Read Borrow data
        System.out.print("Enter Borrow Date (YYYY-MM-DD): ");
        record.setBorrowDate(java.time.LocalDate.parse(sc.nextLine()));

        System.out.print("Enter Return Date (YYYY-MM-DD): ");
        record.setReturnDate(java.time.LocalDate.parse(sc.nextLine()));

        // Read Fine data
        System.out.print("Enter Daily Fine Amount: ");
        record.setFineAmount(sc.nextDouble());
        sc.nextLine();

        System.out.print("Enter Days Late: ");
        record.setDaysLate(sc.nextInt());
        sc.nextLine();

        // Read Payment data
        System.out.print("Enter Payment Date (YYYY-MM-DD): ");
        record.setPaymentDate(java.time.LocalDate.parse(sc.nextLine()));

        System.out.print("Enter Payment Mode: ");
        record.setPaymentMode(sc.nextLine());

        // Display library record
        System.out.println("\n" + "=".repeat(40));
        record.displayLibraryRecord();

        sc.close();
    }
}