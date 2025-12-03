package SmartInsurance;

public class PolicyValidator {
    public static void validateNonEmpty(String s) throws InvalidPolicyDataException {
        if (s == null || s.trim().isEmpty()) {
            throw new InvalidPolicyDataException("Field cannot be empty");
        }
    }
    public static void validatePositive(double value, String fieldName) throws InvalidPolicyDataException {
        if (value <= 0) {
            throw new InvalidPolicyDataException(fieldName + " must be positive");
        }
    }
    public static void validateAge(int age, String fieldName) throws InvalidPolicyDataException {
        if (age < 0) {
            throw new InvalidPolicyDataException(fieldName + " must be >= 0");
        }
    }
}
