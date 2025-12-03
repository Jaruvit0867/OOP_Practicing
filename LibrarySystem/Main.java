package LibrarySystem;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Novel n1 = null;
        Novel n2 = null;
        Novel n3 = null;
        Textbook t1 = null;
        Magazine m1 = null;

        LibraryManager lib = new LibraryManager();

        try {
            n1 = new Novel("N001","Harry Potter");
            lib.addBook(n1);
            t1 = new Textbook("T001","Data Structures");
            lib.addBook(t1);
            m1 = new Magazine("M001","National Geographic");
            lib.addBook(m1);
            n3 = new Novel("N002", "Hello World");
            lib.addBook(n3);
            System.out.println("Create Book Success");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Operate Success");
        }

        try {
            n2 = new Novel("", "Harry Potter");
            lib.addBook(n1);
            System.out.println("Create Book Success");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Operate Success");
        }

        try {
            lib.borrowBook("T001", 11);
            lib.borrowBook("N001",10);
            lib.borrowBook("N002", 20);
            System.out.println("Borrow Book Success");
        } catch (IllegalArgumentException | BookNotAvailableException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Operate Success");
        }

        try {
            lib.borrowBook("T001", 11);
            System.out.println("Borrow Book Success");
        } catch (IllegalArgumentException | BookNotAvailableException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Operate Success");
        }
        
        double fees = lib.returnBook("N001", 3);
        System.out.println("Late fee: " + fees);

        double fees2 = lib.returnBook("T001", 5);
        System.out.println("Late fee: " + fees2);
        
        System.out.println(String.format("[%s can renew: %s]",n1.getBookId(), n1.canRenew()));
        System.out.println(String.format("[%s can renew: %s]",n3.getBookId(), n3.canRenew()));

        lib.printRenewableBooks();

        Map<String, Integer> bookType = lib.countBooksByType();
        System.out.println(bookType);
    }
}
