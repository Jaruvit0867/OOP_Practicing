package exception_3;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Product p1 = new Product("Pen", 10);
        Product p2 = new Product("Bag", -50);
        Product p3 = new Product("Book", 0);

        List<Product> list1 = new ArrayList<>();
        list1.add(p1);
        list1.add(p2);
        list1.add(p3);

        for (Product p : list1) {
            try {
                ProductValidator.validate(p);
            }
            catch (InvalidPriceException e) {
                System.out.println("Error: " + e.getMessage());
            }
            finally {
                System.out.println("Operation Success");
            }
        }
    }
    
}
