package ID_27265.q7;

import ID_27265.q3.Entity;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        RealEstateRecord record = new RealEstateRecord();

        System.out.println("== REAL ESTATE MANAGEMENT SYSTEM ==");
        System.out.println("===           ID: "+new Entity().getId(27265)+"         ===");

        // Read Agency data
        System.out.print("Enter Agency Name: ");
        record.setAgencyName(sc.nextLine());

        System.out.print("Enter Location: ");
        record.setLocation(sc.nextLine());

        System.out.print("Enter Phone Number (10 digits): ");
        record.setPhoneNumber(sc.nextLine());

        // Read Agent data
        System.out.print("Enter Agent Name: ");
        record.setAgentName(sc.nextLine());

        System.out.print("Enter Agent Email: ");
        record.setEmail(sc.nextLine());

        System.out.print("Enter License Number: ");
        record.setLicenseNumber(sc.nextLine());

        // Read Property data
        System.out.print("Enter Property Code: ");
        record.setPropertyCode(sc.nextLine());

        System.out.print("Enter Property Type: ");
        record.setPropertyType(sc.nextLine());

        System.out.print("Enter Price: ");
        record.setPrice(sc.nextDouble());
        sc.nextLine();

        // Read Seller data
        System.out.print("Enter Seller Name: ");
        record.setSellerName(sc.nextLine());

        System.out.print("Enter Seller Contact Number: ");
        record.setContactNumber(sc.nextLine());

        // Read Buyer data
        System.out.print("Enter Buyer Name: ");
        record.setBuyerName(sc.nextLine());

        System.out.print("Enter Buyer Email: ");
        record.setEmail(sc.nextLine());

        // Read Agreement data
        System.out.print("Enter Agreement Date (YYYY-MM-DD): ");
        record.setAgreementDate(java.time.LocalDate.parse(sc.nextLine()));

        System.out.print("Enter Terms: ");
        record.setTerms(sc.nextLine());

        // Read Payment data
        System.out.print("Enter Payment Amount: ");
        record.setPaymentAmount(sc.nextDouble());
        sc.nextLine();

        System.out.print("Enter Payment Date (YYYY-MM-DD): ");
        record.setPaymentDate(java.time.LocalDate.parse(sc.nextLine()));

        // Read Commission data
        System.out.print("Enter Commission Rate (%): ");
        record.setCommissionRate(sc.nextDouble());
        sc.nextLine();

        // Display real estate record
        System.out.println("\n" + "=".repeat(40));
        record.displayRealEstateRecord();

        sc.close();
    }
}