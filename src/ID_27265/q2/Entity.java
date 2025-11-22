package ID_27265.q2;

import java.time.LocalDate;
import java.util.Scanner;

public class Entity {
    private int id;
    private LocalDate createdDate;
    private LocalDate updatedDate;
    Scanner sc=new Scanner(System.in);

    public Entity(int id, LocalDate createdDate, LocalDate updatedDate) throws SchoolDataException {
        this.sc = new Scanner(System.in);
        if (id <= 0)
            throw new SchoolDataException("ID must be greater than 0");
        if (createdDate == null)
            throw new SchoolDataException("Created date cannot be null");
        if (updatedDate == null)
            throw new SchoolDataException("Updated date cannot be null");
        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }

    public Entity() {

    }

    public int getId(int id) { return id; }

    public void setId(int id) {
        while (true) {
            try {
                if (id <= 0) {
                    System.out.print("ID must be greater than 0. Please enter ID again: ");
                    id = Integer.parseInt(sc.nextLine());
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number for ID: ");
            }
        }
        this.id = id;
    }

    public LocalDate getCreatedDate() { return createdDate; }

    public void setCreatedDate(LocalDate createdDate) {
        while (createdDate == null) {
            System.out.print("Created date cannot be null. Please enter date (YYYY-MM-DD): ");
            String input = sc.nextLine();
            try {
                createdDate = LocalDate.parse(input);
            } catch (Exception e) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            }
        }
        this.createdDate = createdDate;
    }

    public LocalDate getUpdatedDate() { return updatedDate; }

    public void setUpdatedDate(LocalDate updatedDate) {
        while (updatedDate == null) {
            System.out.print("Updated date cannot be null. Please enter date (YYYY-MM-DD): ");
            String input = sc.nextLine();
            try {
                updatedDate = LocalDate.parse(input);
            } catch (Exception e) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            }
        }
        this.updatedDate = updatedDate;
    }
}