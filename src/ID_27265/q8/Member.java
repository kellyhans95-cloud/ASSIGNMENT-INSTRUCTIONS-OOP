package ID_27265.q8;

import java.util.Scanner;

public class Member extends Book {
    private String memberName;
    private int memberId;
    private String contactNumber;
    Scanner sc=new Scanner(System.in);

    public Member(int id, String createdDate, String updatedDate,
                  String libraryName, String location, String phoneNumber,
                  String sectionName, String sectionCode,
                  String title, String author, String ISBN,
                  String memberName, int memberId, String contactNumber) throws LibraryDataException {
        super(id, createdDate, updatedDate, libraryName, location, phoneNumber, sectionName, sectionCode, title, author, ISBN);
        this.sc = new Scanner(System.in);

        if (memberName == null || memberName.trim().isEmpty()) {
            throw new LibraryDataException("Member name cannot be empty");
        }
        if (memberId <= 0) {
            throw new LibraryDataException("Member ID must be greater than 0");
        }
        if (contactNumber == null || contactNumber.trim().isEmpty()) {
            throw new LibraryDataException("Contact number cannot be empty");
        }

        this.memberName = memberName;
        this.memberId = memberId;
        this.contactNumber = contactNumber;
    }

    public Member() {
        super();
    }

    public String getMemberName() { return memberName; }

    public void setMemberName(String memberName) {
        while (memberName == null || memberName.trim().isEmpty()) {
            System.out.print("Member name cannot be empty. Please enter member name again: ");
            memberName = sc.nextLine();
        }
        this.memberName = memberName;
    }

    public int getMemberId() { return memberId; }

    public void setMemberId(int memberId) {
        while (true) {
            try {
                if (memberId <= 0) {
                    System.out.print("Member ID must be greater than 0. Please enter member ID again: ");
                    memberId = Integer.parseInt(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for member ID: ");
            }
        }
        this.memberId = memberId;
    }

    public String getContactNumber() { return contactNumber; }

    public void setContactNumber(String contactNumber) {
        while (contactNumber == null || contactNumber.trim().isEmpty()) {
            System.out.print("Contact number cannot be empty. Please enter contact number again: ");
            contactNumber = sc.nextLine();
        }
        this.contactNumber = contactNumber;
    }
}