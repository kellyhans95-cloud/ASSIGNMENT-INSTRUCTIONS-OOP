package ID_27265.q10;

import java.util.Scanner;

public class Category extends Store {
    private String categoryName;
    private String categoryCode;
    Scanner sc=new Scanner(System.in);

    public Category(int id, String createdDate, String updatedDate,
                    String storeName, String address, String email,
                    String categoryName, String categoryCode) throws ShoppingDataException {
        super(id, createdDate, updatedDate, storeName, address, email);
        this.sc = new Scanner(System.in);

        if (categoryName == null || categoryName.trim().isEmpty()) {
            throw new ShoppingDataException("Category name cannot be empty");
        }
        if (!isValidCategoryCode(categoryCode)) {
            throw new ShoppingDataException("Category code must be at least 3 characters");
        }

        this.categoryName = categoryName;
        this.categoryCode = categoryCode;
    }

    public Category() {
        super();
    }

    private boolean isValidCategoryCode(String code) {
        return code != null && code.length() >= 3;
    }

    public String getCategoryName() { return categoryName; }

    public void setCategoryName(String categoryName) {
        while (categoryName == null || categoryName.trim().isEmpty()) {
            System.out.print("Category name cannot be empty. Please enter category name again: ");
            categoryName = sc.nextLine();
        }
        this.categoryName = categoryName;
    }

    public String getCategoryCode() { return categoryCode; }

    public void setCategoryCode(String categoryCode) {
        while (!isValidCategoryCode(categoryCode)) {
            System.out.print("Category code must be at least 3 characters. Please enter category code again: ");
            categoryCode = sc.nextLine();
        }
        this.categoryCode = categoryCode;
    }
}