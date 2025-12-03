package OOP2;
import java.util.*;

public class ShoppingCart {
    private List<Product> item;

    public ShoppingCart() {
        item = new ArrayList<>();
    }

    public void addItem(Product p) {
        item.add(p);
    }

    public double getTotalPrice() {
        double total = 0;
        for (Product i : item) {
            total += i.getPrice();
        }
        return total;
    }

    public void printAllItem() {
        for (Product i : item) {
            i.getInfo();
        }
    }

    public Product getMostExpensiveItem() {
        Product mostExpenive = item.get(0);
        for (Product i : item) {
            if (i.getPrice() > mostExpenive.getPrice()) {
                mostExpenive = i;
            }
        }
        return mostExpenive;
    }

    public double averagePrice() {
        return getTotalPrice() / item.size();
    }

    public void applyDiscount(double percent) {
        double actualprice = (100 - percent) /100;
        for (Product i : item) {
            double newPrice = i.getPrice() * actualprice;
            i.setPrice(newPrice);
        }
    }

    public double getTotalPriceOver(double threshold) {
        double total = 0;
        for (Product i : item) {
            if (i.getPrice() > threshold) {
                total += i.getPrice();
            }
        }
        return total;
    }
}
