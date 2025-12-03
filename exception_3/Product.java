package exception_3;

public class Product {
    private String name;
    private double price;
    
    public Product(String pName, double pPrice) {
        name = pName;
        price = pPrice;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}
