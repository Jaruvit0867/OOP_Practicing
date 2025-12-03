package MultithreadPrac1;

public class Main {
    public static void main(String[] args) {
        LibraryManager_ manager = new LibraryManager_();

        Book b1 = new Book("ISBN001", "Java Basics", true);
        Book b2 = new Book("ISBN002", "Python Guide", true);

        manager.addBook(b1);
        manager.addBook(b2);

        Thread t1 = new Thread(new BorrowTask(manager, "ISBN001"), "Reader-1");
        Thread t2 = new Thread(new BorrowTask(manager, "ISBN001"), "Reader-2");

        t1.start();
        t2.start();
    }
    
}
