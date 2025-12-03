package CoffeShop;

public class Main {
    public static void main(String[] args) {
        OrderManager manager = new OrderManager();
        Espresso e1 = null;
        Latte l1 = null;
        Mocha m1 = null;
        Latte l2 = null;

        try {
            e1 = new Espresso("M");
            l1 = new Latte("L");
            m1 = new Mocha("S");
            l2 = new Latte("S");
            System.out.println("Create order Success");
        } catch (InvalidOrderException | IllegalArgumentException e) {
            System.out.println("Error: " + e);
        } finally {
            System.out.println("Operate Success");
        }

        try {
            Espresso e2 = new Espresso("XL");
            System.out.println("Create order Success");
        } catch (InvalidOrderException | IllegalArgumentException e) {
            System.out.println("Error: " + e);
        } finally {
            System.out.println("Operate Success");
        }

        try {
            manager.addOrder(e1, 2);
            manager.addOrder(l1, 1);
            manager.addOrder(m1, 3);
            System.out.println("Add order Success");
        } catch (InvalidOrderException | IllegalArgumentException e) {
            System.out.println("Error: " + e);
        } finally {
            System.out.println("Operate Success");
        }

        try {
            manager.addOrder(l2, 3);
            System.out.println("Add order Success");
        } catch (InvalidOrderException | IllegalArgumentException e) {
            System.out.println("Error: " + e);
        } finally {
            System.out.println("Operate Success");
        }

        try {
            manager.addOrder(l1, 0);
            System.out.println("Add order Success");
        } catch (InvalidOrderException | IllegalArgumentException e) {
            System.out.println("Error: " + e);
        } finally {
            System.out.println("Operate Success");
        }

        System.out.println("Total Sales: " + manager.getTotalSales());
        manager.printDiscountableItems();
        System.out.println(manager.groupSalesByType());
    }
    

}
