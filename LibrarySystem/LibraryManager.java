package LibrarySystem;

import java.util.*;

public class LibraryManager {
    private List<Book> books;

    public LibraryManager() {
        books = new ArrayList<>();
    }

    public void addBook(Book b) {
        books.add(b);
    }

    public void borrowBook(String bookId, int borrowedDays) throws BookNotAvailableException{
        for (Book b : books) {
            if (b.getBookId().equals(bookId)) {
                LibraryValidator.validateAvailable(b);
                b.borrow();
                b.setBorrowedDays(borrowedDays);
            }
        }
    }


    public double returnBook(String bookId, int daysLate) {
        double lateFees = 0;
        for (Book b : books) {
            if (b.getBookId().equals(bookId)) {
                b.returnBook();
                lateFees = b.calculateFee(daysLate);
            }
        }
        return lateFees;
    }

    public double getTotalLateFees(int daysLate) {
        double totalFees = 0;
        for (Book b : books) {
            totalFees += b.calculateFee(daysLate);
        }
        return totalFees;
    }

    public void printRenewableBooks() {
        for (Book b : books) {
            if (b instanceof Renewable) {
                System.out.println("Renewable Books" + b.getInfo());
            }
        }
    }

    public Map<String, Integer> countBooksByType() {
        Map<String, Integer> map1 = new HashMap<>();
        for (Book b : books) {
            if (map1.containsKey(b.getType())) {
                map1.put(b.getType(), map1.get(b.getType()) + 1);
            }
            else {
                map1.put(b.getType(), 1);
            }
        }
        return map1;
    }
}
