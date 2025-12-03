package CoffeShop;

public class OrderValidator {
    public static void validateSize(String size) throws InvalidOrderException {
        if (!size.equals("S") && !size.equals("M") && !size.equals("L")) {
            throw new InvalidOrderException("Size available only S/M/L");
        }
    }

    public static void validateQuantity(int qty) {
        if (qty <= 0) {
            throw new IllegalArgumentException("Quantity cannot less than or equal 0");
        }
    }
}
