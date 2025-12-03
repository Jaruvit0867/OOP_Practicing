package exception_handling_1;

public class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        AccountValidator.validatePositive(initialBalance, "balance");
        this.balance = initialBalance;
    } 

    public void withdraw(double amount) throws InsufficientFundException{
        AccountValidator.validateSufficientFund(balance, amount);
        balance -= amount;
    }

    public double getBalance() {
        return balance;
    }
}
