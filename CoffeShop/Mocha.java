package CoffeShop;

public class Mocha extends Coffee implements Discountable{
    public Mocha(String size) throws InvalidOrderException {
        super("Mocha", size, 55.0);
    }

    @Override
    public double calculatePrice() {
        double price = getBasePrice();
        if (getSize().equals("S")) {
            return getBasePrice();
        }
        if (getSize().equals("M")) {
            return getBasePrice() + 15;
        }
        if (getSize().equals("L")) {
            return getBasePrice() + 30;
        }
        return price;
    }

    @Override
    public double applyDiscount(double percent) {
        return calculatePrice() - ((percent/100) * calculatePrice());
    }
}
