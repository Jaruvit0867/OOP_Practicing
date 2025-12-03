package exception_handling_1;

public class Main {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount(1000);
        try {
            acc.withdraw(300);
            System.out.println(acc.getBalance());
        } catch (InsufficientFundException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Operate Success");
        }

        try {
            acc.withdraw(5000);
        } catch (InsufficientFundException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Operate Success");
        }
        
        try {
            BankAccount bad = new BankAccount(-100);
        } catch (IllegalArgumentException e) {
            System.out.println("Error : " + e.getMessage());
        } finally {
            System.out.println("Operate Success");
        }
        
    }
}
