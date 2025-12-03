package SmartDelivery;

import java.util.*;

public class DeliveryManager {
    private List<Transport> vehicles;

    public DeliveryManager() {
        vehicles = new ArrayList<>();
    }

    public void addTransport(Transport t) {
        vehicles.add(t);
    }

    public void printAll() {
        System.out.println("\n---- All Vehicle ----");
        for (Transport t : vehicles) {
            System.out.println(t.getInfo());
        }
        System.out.println("---------------------\n");
    }

    public void printFlyable() {
        System.out.println("\n---- Flyable ----");
        for (Transport t : vehicles) {
            if (t instanceof Flyable) {
                System.out.println(t.getInfo());
            }
        }
        System.out.println("---------------------\n");
    }

    public void printDiveable() {
        System.out.println("\n---- Driveable ----");
        for (Transport t : vehicles) {
            if (t instanceof Drivable) {
                System.out.println(t.getInfo());
            }
        }
        System.out.println("---------------------\n");
    }

    public Transport getFastest() {
        Transport fastest = vehicles.get(0);
        for (Transport t : vehicles) {
            if (t.getMaxSpeed() > fastest.getMaxSpeed()) {
                fastest = t;
            }
        }
        return fastest;
    }

    public Transport getBestDeliveryScore() {
        Transport bestscore = vehicles.get(0);
        for (Transport t : vehicles) {
            if (t.getDeliveryScore() > bestscore.getDeliveryScore()) {
                bestscore = t;
            }
        }
        return bestscore;
    }

    public double getTotalCapacityByType(String type) {
        double total = 0;
        for (Transport t : vehicles) {
            if (t.getType().equals(type)) {
                total += t.getCapacity();
            }
        }
        return total;
    }
    
    public Map<String, Integer> groupCountByType() {
        Map<String, Integer> groupCount = new HashMap<>();
        for (Transport t : vehicles) {
            if (groupCount.containsKey(t.getType())) {
                groupCount.put(t.getType(), groupCount.get(t.getType()) + 1);
            }
            else {
                groupCount.put(t.getType(), 1);
            }
        }
        return groupCount;
    }
}
