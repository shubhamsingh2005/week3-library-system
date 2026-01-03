package library;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final String BOOKS = "data/books.txt";
    private static final String MEMBERS = "data/members.txt";

    public static void main(String[] args) {
        List<Book> books = FileHandler.loadBooks(BOOKS);
        List<Member> members = FileHandler.loadMembers(MEMBERS);
        Library lib = new Library(books, members);
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Add Book  2.View Books  3.Add Member  4.Borrow  5.Return  6.Stats  7.Exit");
            int c = sc.nextInt(); sc.nextLine();

            switch (c) {
                case 1 -> {
                    System.out.print("ISBN: "); String i = sc.nextLine();
                    System.out.print("Title: "); String t = sc.nextLine();
                    System.out.print("Author: "); String a = sc.nextLine();
                    System.out.print("Year: "); int y = sc.nextInt();
                    lib.addBook(new Book(i, t, a, y));
                }
                case 2 -> lib.getBooks().forEach(System.out::println);
                case 3 -> {
                    System.out.print("ID: "); String id = sc.nextLine();
                    System.out.print("Name: "); String n = sc.nextLine();
                    lib.addMember(new Member(id, n));
                }
                case 4 -> {
                    System.out.print("ISBN: "); String i = sc.nextLine();
                    System.out.print("Member ID: "); String m = sc.nextLine();
                    System.out.println(lib.borrowBook(i, m) ? "Borrowed" : "Failed");
                }
                case 5 -> {
                    System.out.print("ISBN: "); String i = sc.nextLine();
                    System.out.println(lib.returnBook(i) ? "Returned" : "Failed");
                }
                case 6 -> lib.showStats();
                case 7 -> {
                    FileHandler.saveBooks(BOOKS, books);
                    FileHandler.saveMembers(MEMBERS, members);
                    System.out.println("Saved. Exit.");
                    return;
                }
            }
        }
    }
}
