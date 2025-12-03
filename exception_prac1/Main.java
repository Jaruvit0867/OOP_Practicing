package exception_prac1;

public class Main {
    public static void main(String[] args) {
        try {
            User u1 = new User("Tom", "12345678", 25);
            System.out.println("Create Account Success");
        } catch (InvalidRegistrationException | IllegalArgumentException e) {
            System.out.println("Error : " + e.getMessage());
        } finally {
            System.out.println("Operation Success");
        }
        
        try {
            User u2 = new User("Tommy", "1234", 25);
            System.out.println("Create Account Success");
        } catch (InvalidRegistrationException | IllegalArgumentException e) {
            System.out.println("Error : " + e.getMessage());
        } finally {
            System.out.println("Operation Success");
        }

        try {
            User u3 = new User("Tommy", "12345678", 10);
            System.out.println("Create Account Success");
        } catch (InvalidRegistrationException e) {
            System.out.println("Error : " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error : " + e.getMessage());
        } finally {
            System.out.println("Operation Success");
        }

        try {
            User u4 = new User("Tommy", "12345678", 25);
            System.out.println("Create Account Success");
        } catch (InvalidRegistrationException e) {
            System.out.println("Error : " + e.getMessage());
        } finally {
            System.out.println("Operation Success");
        }

    }
}
