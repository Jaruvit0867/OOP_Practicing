package OOP2;

public class Book extends Product {
    private String author;
    private int pages;

    public Book(String name, double price, String bookAuthor, int bookPages) {
        super(name, price);
        author = bookAuthor;
        pages = bookPages;
    }

    @Override
    public void getInfo() {
        System.out.println(String.format("Book: %s by %s, Price: %.2f, Pages: %s", getName(), author, getPrice(), pages));
    }
    
}
