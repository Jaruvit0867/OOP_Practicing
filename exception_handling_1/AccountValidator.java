package exception_handling_1;

public class AccountValidator {
    public static void validatePositive(double amount, String fieldname) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Input can't be negative");
        }
    }

    public static void validateSufficientFund(double balance, double amount) throws InsufficientFundException {
        if (amount > balance) {
            throw new InsufficientFundException("Invalid amount");
        }
    }
}
