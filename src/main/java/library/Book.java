package library;

import java.time.LocalDate;

public class Book {
    private String isbn;
    private String title;
    private String author;
    private int year;
    private boolean available;
    private String borrowedBy;
    private LocalDate dueDate;

    public Book(String isbn, String title, String author, int year) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.year = year;
        this.available = true;
    }

    public String getIsbn() { return isbn; }
    public boolean isAvailable() { return available; }
    public String getBorrowedBy() { return borrowedBy; }
    public LocalDate getDueDate() { return dueDate; }

    public void borrow(String memberId) {
        this.available = false;
        this.borrowedBy = memberId;
        this.dueDate = LocalDate.now().plusDays(14);
    }

    public void returnBook() {
        this.available = true;
        this.borrowedBy = null;
        this.dueDate = null;
    }

    public String toFileString() {
        return isbn + "|" + title + "|" + author + "|" + year + "|" +
               available + "|" + borrowedBy + "|" + dueDate;
    }

    public static Book fromFile(String line) {
        String[] p = line.split("\\|");
        Book b = new Book(p[0], p[1], p[2], Integer.parseInt(p[3]));
        b.available = Boolean.parseBoolean(p[4]);
        b.borrowedBy = "null".equals(p[5]) ? null : p[5];
        b.dueDate = "null".equals(p[6]) ? null : LocalDate.parse(p[6]);
        return b;
    }

    @Override
    public String toString() {
        if (available)
            return isbn + " | " + title + " | " + author + " | " + year + " | Available";
        return isbn + " | " + title + " | " + author + " | " + year +
               " | Borrowed by: " + borrowedBy + " | Due: " + dueDate;
    }
}
