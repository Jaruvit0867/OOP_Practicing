package LibrarySystem;

public abstract class Book {
    private String bookId;
    private String title;
    private boolean isAvailable;
    private int borrowedDays;

    public Book(String bookId, String title, boolean isAvailable, int borrowedDays) {
        LibraryValidator.validateNotEmpty(bookId, "bookId");
        LibraryValidator.validateNotEmpty(title, "title");
        
        this.bookId = bookId;
        this.title = title;
        this.isAvailable = isAvailable;
        this.borrowedDays = borrowedDays;
    }
    
    public String getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public boolean getIsAvailable() {
        return isAvailable;
    }

    public int getBorrowedDays() {
        return borrowedDays;
    }

    public void setBorrowedDays(int NewBorrowedDays) {
        borrowedDays = NewBorrowedDays;
    }

    abstract double calculateFee(int daysLate);

    abstract String getType();

    public void borrow() {
        isAvailable = false;
    }

    public void returnBook() {
        isAvailable = true;
        borrowedDays = 0;
    }

    public String getInfo() {
        return String.format("[BookID: %s], [Title: %s], [Is available: %s], [Borrowed days: %s]", bookId, title, isAvailable, borrowedDays);
    }
}
