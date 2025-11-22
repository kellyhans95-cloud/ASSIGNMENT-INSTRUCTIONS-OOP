package ID_27265.q8;

import java.util.Scanner;

public class Book extends Section {
    private String title;
    private String author;
    private String ISBN;
    Scanner sc;

    public Book(int id, String createdDate, String updatedDate,
                String libraryName, String location, String phoneNumber,
                String sectionName, String sectionCode,
                String title, String author, String ISBN) throws LibraryDataException {
        super(id, createdDate, updatedDate, libraryName, location, phoneNumber, sectionName, sectionCode);
        this.sc = new Scanner(System.in);

        if (title == null || title.trim().isEmpty()) {
            throw new LibraryDataException("Title cannot be empty");
        }
        if (author == null || author.trim().isEmpty()) {
            throw new LibraryDataException("Author cannot be empty");
        }
        if (!isValidISBN(ISBN)) {
            throw new LibraryDataException("ISBN must be at least 10 characters");
        }

        this.title = title;
        this.author = author;
        this.ISBN = ISBN;
    }

    public Book() {
        super();
    }

    private boolean isValidISBN(String isbn) {
        return isbn != null && isbn.length() >= 10;
    }

    public String getTitle() { return title; }

    public void setTitle(String title) {
        while (title == null || title.trim().isEmpty()) {
            System.out.print("Title cannot be empty. Please enter title again: ");
            title = sc.nextLine();
        }
        this.title = title;
    }

    public String getAuthor() { return author; }

    public void setAuthor(String author) {
        while (author == null || author.trim().isEmpty()) {
            System.out.print("Author cannot be empty. Please enter author again: ");
            author = sc.nextLine();
        }
        this.author = author;
    }

    public String getISBN() { return ISBN; }

    public void setISBN(String ISBN) {
        while (!isValidISBN(ISBN)) {
            System.out.print("ISBN must be at least 10 characters. Please enter ISBN again: ");
            ISBN = sc.nextLine();
        }
        this.ISBN = ISBN;
    }
}