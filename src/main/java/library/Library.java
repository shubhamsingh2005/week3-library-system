package library;

import java.util.List;

public class Library {
    private List<Book> books;
    private List<Member> members;

    public Library(List<Book> books, List<Member> members) {
        this.books = books;
        this.members = members;
    }

    public void addBook(Book b) { books.add(b); }
    public void addMember(Member m) { members.add(m); }

    public Book findBook(String isbn) {
        return books.stream().filter(b -> b.getIsbn().equals(isbn)).findFirst().orElse(null);
    }

    public Member findMember(String id) {
        return members.stream().filter(m -> m.getId().equals(id)).findFirst().orElse(null);
    }

    public boolean borrowBook(String isbn, String memberId) {
        Book b = findBook(isbn);
        Member m = findMember(memberId);
        if (b == null || m == null || !b.isAvailable()) return false;
        b.borrow(memberId);
        m.borrowBook(isbn);
        return true;
    }

    public boolean returnBook(String isbn) {
        Book b = findBook(isbn);
        if (b == null || b.isAvailable()) return false;
        Member m = findMember(b.getBorrowedBy());
        if (m != null) m.returnBook(isbn);
        b.returnBook();
        return true;
    }

    public void showStats() {
        long available = books.stream().filter(Book::isAvailable).count();
        System.out.println("Total Books: " + books.size());
        System.out.println("Available: " + available);
        System.out.println("Borrowed: " + (books.size() - available));
        System.out.println("Members: " + members.size());
    }

    public List<Book> getBooks() { return books; }
}
