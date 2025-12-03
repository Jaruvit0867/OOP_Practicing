package exception_3;

public class ProductValidator {
    public static void validate(Product p) throws InvalidPriceException {
        if (p.getPrice() < 0) {
            throw new InvalidPriceException("Price cannot be negative");
        }
        else if (p.getPrice() == 0) {
            throw new InvalidPriceException("Price cannot be zero");
        }
        else {
            System.out.println("Valid product: " + p.getName());
        }
    }
}
