package MultithreadPrac1;

public class BorrowTask implements Runnable {
    private LibraryManager_ manager;
    private String isbn;

    public BorrowTask(LibraryManager_ manager, String isbn) {
        this.manager = manager;
        this.isbn = isbn;
    }

    @Override
    public void run() {
        try {
            manager.borrowBook(isbn);
        } catch (Exception e) {
            System.out.println(Thread.currentThread().getName() + ": " + e.getMessage());
        }
    }
}
