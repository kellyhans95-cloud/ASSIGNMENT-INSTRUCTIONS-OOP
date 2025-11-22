package ID_27265.q7;

import java.util.Scanner;

public class Agent extends Agency {
    private String agentName;
    private String email;
    private String licenseNumber;
    Scanner sc;

    public Agent(int id, String createdDate, String updatedDate,
                 String agencyName, String location, String phoneNumber,
                 String agentName, String email, String licenseNumber) throws RealEstateDataException {
        super(id, createdDate, updatedDate, agencyName, location, phoneNumber);
        this.sc = new Scanner(System.in);

        if (agentName == null || agentName.trim().isEmpty()) {
            throw new RealEstateDataException("Agent name cannot be empty");
        }
        if (!isValidEmail(email)) {
            throw new RealEstateDataException("Invalid email format");
        }
        if (licenseNumber == null || licenseNumber.trim().isEmpty()) {
            throw new RealEstateDataException("License number cannot be empty");
        }

        this.agentName = agentName;
        this.email = email;
        this.licenseNumber = licenseNumber;
    }

    public Agent() {
        super();
    }

    private boolean isValidEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }

    public String getAgentName() { return agentName; }

    public void setAgentName(String agentName) {
        while (agentName == null || agentName.trim().isEmpty()) {
            System.out.print("Agent name cannot be empty. Please enter agent name again: ");
            agentName = sc.nextLine();
        }
        this.agentName = agentName;
    }

    public String getEmail() { return email; }

    public void setEmail(String email) {
        while (!isValidEmail(email)) {
            System.out.print("Invalid email format. Please enter email again: ");
            email = sc.nextLine();
        }
        this.email = email;
    }

    public String getLicenseNumber() { return licenseNumber; }

    public void setLicenseNumber(String licenseNumber) {
        while (licenseNumber == null || licenseNumber.trim().isEmpty()) {
            System.out.print("License number cannot be empty. Please enter license number again: ");
            licenseNumber = sc.nextLine();
        }
        this.licenseNumber = licenseNumber;
    }
}