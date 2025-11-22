package ID_27265.q8;

import java.util.Scanner;

public class Section extends Library {
    private String sectionName;
    private String sectionCode;
    Scanner sc=new Scanner(System.in);

    public Section(int id, String createdDate, String updatedDate,
                   String libraryName, String location, String phoneNumber,
                   String sectionName, String sectionCode) throws LibraryDataException {
        super(id, createdDate, updatedDate, libraryName, location, phoneNumber);
        this.sc = new Scanner(System.in);

        if (sectionName == null || sectionName.trim().isEmpty()) {
            throw new LibraryDataException("Section name cannot be empty");
        }
        if (!isValidSectionCode(sectionCode)) {
            throw new LibraryDataException("Section code must be at least 3 characters");
        }

        this.sectionName = sectionName;
        this.sectionCode = sectionCode;
    }

    public Section() {
        super();
    }

    private boolean isValidSectionCode(String code) {
        return code != null && code.length() >= 3;
    }

    public String getSectionName() { return sectionName; }

    public void setSectionName(String sectionName) {
        while (sectionName == null || sectionName.trim().isEmpty()) {
            System.out.print("Section name cannot be empty. Please enter section name again: ");
            sectionName = sc.nextLine();
        }
        this.sectionName = sectionName;
    }

    public String getSectionCode() { return sectionCode; }

    public void setSectionCode(String sectionCode) {
        while (!isValidSectionCode(sectionCode)) {
            System.out.print("Section code must be at least 3 characters. Please enter section code again: ");
            sectionCode = sc.nextLine();
        }
        this.sectionCode = sectionCode;
    }
}