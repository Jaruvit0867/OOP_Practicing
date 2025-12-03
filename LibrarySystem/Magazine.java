package LibrarySystem;

public class Magazine extends Book{
    public Magazine(String bookId, String title) {
        super(bookId, title, true, 0);
    }

    @Override
    public double calculateFee(int daysLate) {
        double fees = daysLate * 3;
        return fees;
    }

    @Override
    public String getType() {
        return "Magazine";
    }
}
