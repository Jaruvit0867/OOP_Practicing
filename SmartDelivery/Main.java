package SmartDelivery;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Drone d1 = new Drone("D01", 50, 3.3, 100);
        Drone d2 = new Drone("D23", 68, 2, 88);

        Truck t1 = new Truck("T98", 130, 588.2, 6);
        Truck t2 = new Truck("T55", 110, 1022.44, 8);

        Bike b1 = new Bike("B5", 150, 33.41, false);
        Bike b2 = new Bike("BE04", 100, 15.2, true);

        DeliveryManager m1 = new DeliveryManager();
        m1.addTransport(d1);
        m1.addTransport(d2);
        m1.addTransport(t1);
        m1.addTransport(t2);
        m1.addTransport(b1);
        m1.addTransport(b2);

        m1.printAll();
        m1.printFlyable();
        m1.printDiveable();

        Transport fastest = m1.getFastest();
        System.out.println(String.format("\n---- Fastest Transport Info ----\n%s\n---------------------\n",fastest.getInfo()));

        Transport bestScore = m1.getBestDeliveryScore();
        System.out.println(String.format("\n---- Best Transport ----\n%s\n---------------------\n",bestScore.getInfo()));

        System.out.println(String.format("\n---- Total All Truck Capacity ----\n%s\n---------------------\n", m1.getTotalCapacityByType("Truck")));
        System.out.println(String.format("\n---- Total All Bike Capacity ----\n%s\n---------------------\n", m1.getTotalCapacityByType("Bike")));
        System.out.println(String.format("\n---- Total All Drone Capacity ----\n%s\n---------------------\n", m1.getTotalCapacityByType("Drone")));

        System.out.println(String.format("\n---- Count Of Each Type ----"));
        Map<String, Integer> groupType = m1.groupCountByType();
        for (String type : groupType.keySet()) {
            int count = groupType.get(type);
            System.out.println(String.format("Type: %s, Count: %s", type, count));
        }
        System.out.println("---------------------\n");
    }
    
}
