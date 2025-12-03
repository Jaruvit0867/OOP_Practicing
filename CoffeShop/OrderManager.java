package CoffeShop;

import java.util.*;

public class OrderManager {
    private List<Coffee> orders;

    public OrderManager() {
        orders = new ArrayList<>();
    }

    public void addOrder(Coffee c, int qty) throws InvalidOrderException {
        OrderValidator.validateQuantity(qty);

        for (int count = 0; count < qty; count++) {
            orders.add(c);
        }
    }

    public double getTotalSales() {
        double total = 0;
        for (Coffee c : orders) {
            total += c.calculatePrice();
        }
        return total;
    }

    public void printDiscountableItems() {
        Map<String, Integer> map1 = new HashMap<>();
        int count = 0;
        for (Coffee c : orders) {
            if (c instanceof Discountable) {
                if (map1.containsKey(c.getName())) {
                    map1.put(c.getName(), count += 1);
                }
                else {
                    map1.put(c.getName(), count = 1);
                }
            }
        }
        for (String menuName : map1.keySet()) {
            System.out.println(menuName);
        }
    }

    public Map<String, Double> groupSalesByType() {
        Map<String, Double> groupS = new HashMap<>();
        for (Coffee c : orders) {
            if (groupS.containsKey(c.getName())) {
                groupS.put(c.getName(), groupS.get(c.getName()) + c.calculatePrice());
            }
            else {
                groupS.put(c.getName(), c.calculatePrice());
            }
        }
        return groupS;
    }
    
}
