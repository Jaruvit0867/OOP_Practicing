package CoffeShop;

public abstract class Coffee {
    private String name;
    private String size;
    private double basePrice;

    public Coffee(String name, String size, double basePrice) throws InvalidOrderException{
        OrderValidator.validateSize(size);
        
        this.name = name;
        this.size = size;
        this.basePrice = basePrice;
    }

    public String getName() {
        return name;
    }

    public String getSize() {
        return size;
    }

    public double getBasePrice() {
        return basePrice;
    }

    abstract double calculatePrice();

    public String getInfo() {
        return String.format("[%s], [Size: %s], [Baseprice: %s]", name, size, basePrice);
    }
}
