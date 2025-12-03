package OOP2;

public class Product {
    private String name;
    private double price;

    public Product(String productName, double productPrice) {
        name = productName;
        price = productPrice;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double newPrice) {
        price = newPrice;
    }

    public void getInfo() {
        System.out.println(String.format("Product :%s, Price :%.2f", name, price));
    }

}
