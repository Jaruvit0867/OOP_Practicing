package LibrarySystem;

public class Textbook extends Book implements Renewable{
    public Textbook(String bookId, String title) {
        super(bookId, title, true, 0);
    }

    @Override
    public double calculateFee(int daysLate) {
        double fees = daysLate * 10;
        return fees;
    }

    @Override
    public String getType() {
        return "Textbook";
    }

    @Override
    public boolean canRenew() {
        if (getBorrowedDays() <= 21) {
            return true;
        }
        else {
            return false;
        }
    }

    @Override
    public void renew() {
        int borrowedDays = getBorrowedDays();
        if (canRenew() == true) {
            borrowedDays += 7;
            setBorrowedDays(borrowedDays);
        }
    }
}
