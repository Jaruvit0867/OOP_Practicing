package MultithreadPrac1;

import java.util.*;

public class LibraryManager_ {
    private List<Book> books;

    public LibraryManager_() {
        books = new ArrayList<>();
    }

    public void addBook(Book b) {
        books.add(b);
        System.out.println(String.format("Added Book: %s", b.bookInfo()));
    }

    public synchronized Book findBook(String isbn) throws BookNotFoundException {
        System.out.println("Finding Books...");
        Book book = null;
        for (Book b : books) {
            if (b.getIsbn().equals(isbn)) {
                System.out.println(String.format("Book Info: %s", b.bookInfo()));
                return book = b;
            }
        }
        ValidatorSystem.validateFindBook(isbn);
        return book;
    }

    public synchronized void borrowBook(String isbn) throws BookNotFoundException, BookUnavailableException {
        System.out.println("===Borrowing Book===");
        Book book = findBook(isbn);
        book.borrow();
        System.out.println("Borrow Success");
        System.out.println("\n");
    }

    public void listAvailableBooks() {
        System.out.println("=== Available Books ===");
        for (Book b : books) {
            if (b.getAvailable() == true) {
                System.out.println(b.bookInfo());
            }
        }
        System.out.println("\n");
    }
}
