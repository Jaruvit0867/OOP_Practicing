package OOP2;

public class Main {
    public static void main(String[] args) {
        Book b1 = new Book("GetRich", 255, "J.Olsen", 157);
        Book b2 = new Book("CookingMaster", 149, "Chef.Pom", 99);
        Electronics e1 = new Electronics("mouse", 599, "Razer", 12);
        Electronics e2 = new Electronics("keyboard", 1299, "Wooting", 24);

        ShoppingCart s1 = new ShoppingCart();
        s1.addItem(b1);
        s1.addItem(b2);
        s1.addItem(e1);
        s1.addItem(e2);

        s1.printAllItem();
        System.out.println(String.format("Total Price: %.2f", s1.getTotalPrice()));
        System.out.println(String.format("Average Price: %.2f", s1.averagePrice()));

        Product mostExpensive = s1.getMostExpensiveItem();
        System.out.println(String.format("Most Expensive Item: %s, Price: %.2f", mostExpensive.getName(), mostExpensive.getPrice()));

        //ลดราคา %
        s1.applyDiscount(15);

        s1.printAllItem();
        System.out.println(String.format("Total Price: %.2f", s1.getTotalPrice()));
        System.out.println(String.format("Average Price: %.2f", s1.averagePrice()));

        System.out.println(String.format("Most Expensive Item: %s, Price: %.2f", mostExpensive.getName(), mostExpensive.getPrice()));
        System.out.println(String.format("Total Price more than 500 : %.2f", s1.getTotalPriceOver(500)));

    }
}
