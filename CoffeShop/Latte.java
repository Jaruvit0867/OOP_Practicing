package CoffeShop;

public class Latte extends Coffee implements Discountable {
    public Latte(String size) throws InvalidOrderException{
        super("Latte", size, 50.0);
    }

    @Override
    public double calculatePrice() {
        double price = getBasePrice();
        if (getSize().equals("S")) {
            return price;
        }
        if (getSize().equals("M")) {
            return price + 15;
        }
        if (getSize().equals("L")) {
            return price + 30;
        }
        return price;
    }

    @Override
    public double applyDiscount(double percent) {
        return calculatePrice() - ((percent/100) * calculatePrice());
    }
}
