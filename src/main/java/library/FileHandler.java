package library;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {

    public static List<Book> loadBooks(String path) {
        List<Book> books = new ArrayList<>();
        File f = new File(path);
        if (!f.exists()) return books;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                books.add(Book.fromFile(line));
            }
        } catch (IOException e) {
            System.out.println("Error reading books file.");
        }
        return books;
    }

    public static void saveBooks(String path, List<Book> books) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(path))) {
            for (Book b : books) pw.println(b.toFileString());
        } catch (IOException e) {
            System.out.println("Error saving books file.");
        }
    }

    public static List<Member> loadMembers(String path) {
        List<Member> members = new ArrayList<>();
        File f = new File(path);
        if (!f.exists()) return members;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                members.add(Member.fromFile(line));
            }
        } catch (IOException e) {
            System.out.println("Error reading members file.");
        }
        return members;
    }

    public static void saveMembers(String path, List<Member> members) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(path))) {
            for (Member m : members) pw.println(m.toFileString());
        } catch (IOException e) {
            System.out.println("Error saving members file.");
        }
    }
}
