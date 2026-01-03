package library;

import java.util.ArrayList;
import java.util.List;

public class Member {
    private String id;
    private String name;
    private List<String> borrowedBooks = new ArrayList<>();

    public Member(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() { return id; }
    public List<String> getBorrowedBooks() { return borrowedBooks; }

    public void borrowBook(String isbn) {
        borrowedBooks.add(isbn);
    }

    public void returnBook(String isbn) {
        borrowedBooks.remove(isbn);
    }

    public String toFileString() {
        return id + "|" + name + "|" + String.join(",", borrowedBooks);
    }

    public static Member fromFile(String line) {
        String[] p = line.split("\\|");
        Member m = new Member(p[0], p[1]);
        if (p.length > 2 && !p[2].isEmpty()) {
            for (String isbn : p[2].split(",")) {
                m.borrowedBooks.add(isbn);
            }
        }
        return m;
    }
}
