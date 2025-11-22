package ID_27265.q5;

import java.util.Scanner;

public class Branch extends Company {
    private String branchName;
    private String locationCode;
    Scanner sc=new Scanner(System.in);

    public Branch(int id, String createdDate, String updatedDate,
                  String companyName, String address, String phoneNumber,
                  String branchName, String locationCode) throws RentalDataException {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber);
        this.sc = new Scanner(System.in);

        // Validate and set branch attributes
        if (branchName == null || branchName.trim().isEmpty()) {
            throw new RentalDataException("Branch name cannot be empty");
        }
        if (!isValidLocationCode(locationCode)) {
            throw new RentalDataException("Location code must be at least 3 characters");
        }

        this.branchName = branchName;
        this.locationCode = locationCode;
    }

    public Branch() {

    }

    // Validation method for location code
    private boolean isValidLocationCode(String code) {
        return code != null && code.length() >= 3;
    }

    // Getters and setters with validation
    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        while (branchName == null || branchName.trim().isEmpty()) {
            System.out.print("Branch name cannot be empty. Please enter branch name again: ");
            branchName = sc.nextLine();
        }
        this.branchName = branchName;
    }

    public String getLocationCode() {
        return locationCode;
    }

    public void setLocationCode(String locationCode) {
        while (!isValidLocationCode(locationCode)) {
            System.out.print("Location code must be at least 3 characters. Please enter location code again: ");
            locationCode = sc.nextLine();
        }
        this.locationCode = locationCode;
    }
}