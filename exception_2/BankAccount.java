package exception_2;

public class BankAccount {
    private double balance;

    public BankAccount(double bankBalance) {
        balance = bankBalance;
    }

    public void deposit(double amount) throws NegativeAmountException {
        if(amount < 0) {
            throw new NegativeAmountException("Amount cannot be negative");
        }
        else {
            balance += amount;
        }
    }
}
