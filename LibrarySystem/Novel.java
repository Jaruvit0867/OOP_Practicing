package LibrarySystem;

public class Novel extends Book implements Renewable{
    public Novel(String bookId, String title) {
        super(bookId, title, true, 0);
    }

    @Override
    public double calculateFee(int daysLate) {
        double fees = daysLate * 5;
        return fees;
    }

    @Override
    public String getType() {
        return "Novel";
    }

    @Override
    public boolean canRenew() {
        if (getBorrowedDays() <= 14) {
            return true;
        }
        else {
            return false;
        }
    }

    @Override
    public void renew() {
        int borrowedDays = getBorrowedDays();
        if(canRenew() == true) {
            borrowedDays += 7;
            setBorrowedDays(borrowedDays);
        }
    }
}
