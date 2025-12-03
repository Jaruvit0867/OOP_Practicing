package exception_2;

public class Main {
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount(100);
        try {
            b1.deposit(-50);
        }
        catch (NegativeAmountException e) {
            System.out.println("Deposit Failed " + e.getMessage());
        }
        finally {
            System.out.println("Operation Finished");
        }
    }
}
