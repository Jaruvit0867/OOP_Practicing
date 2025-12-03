package exception_prac1;

public class RegisterValidator {
    public static void validateUsername (String username) throws InvalidRegistrationException{
        if (username.length() < 4 || username.length() > 20) {
            throw new InvalidRegistrationException("Username length need to be 4-20 characters");
        }
    }

    public static void validatePassword(String password) throws InvalidRegistrationException {
        if (password.length() < 8) {
            throw new InvalidRegistrationException("Password length need to be equal 8 or more characters");
        }
    }

    public static void validateAge(int age) {
        if (age < 13 || age > 120) {
            throw new IllegalArgumentException("Age need to be more than 13 and less than 120");
        }
    }
}
