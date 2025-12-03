package MultithreadPrac1;

public class Book {
    private String isbn;
    private String title;
    private boolean available;

    public Book(String isbn, String title, boolean available) {
        this.isbn = isbn;
        this.title = title;
        this.available = available;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public boolean getAvailable() {
        return available;
    }

    public void borrow() throws BookUnavailableException {
        ValidatorSystem.validateAvailableBook(available);
        available = false;
    }

    public String bookInfo() {
        return String.format("[%s], [%s], [%s]", isbn, title, available);
    }
}
