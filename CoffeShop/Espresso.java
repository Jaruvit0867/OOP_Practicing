package CoffeShop;

public class Espresso extends Coffee {
    public Espresso(String size) throws InvalidOrderException{
        super("Espresso", size, 40.0);
    }

    @Override
    public double calculatePrice() {
        double price = getBasePrice();
        if (getSize().equals("S")) {
            return price;
        }
        if (getSize().equals("M")) {
            return price + 10;
        }
        if (getSize().equals("L")) {
            return price + 20;
        }
        return price;
    }
}
