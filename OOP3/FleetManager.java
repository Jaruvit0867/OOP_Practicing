package OOP3;

import java.util.*;

public class FleetManager {
    private List<Transport> fleet;

    public FleetManager() {
        fleet = new ArrayList<>();
    }

    public void addTransport(Transport t) {
        fleet.add(t);
    }

    public void printAll() {
        for (Transport t: fleet) {
            System.out.println(t.getInfo());
        }
    }

    public int countByType(String type) {
        int count = 0;
        for (Transport t : fleet) {
            if (t.getType().equals(type)) {
                count += 1;
            }
        }
        return count;
    }

    public Transport getFastest() {
        Transport fastest_t = fleet.get(0);
        for (Transport t : fleet) {
            if (t.getMaxSpeed() > fastest_t.getMaxSpeed()) {
                fastest_t = t;
            }
        }
        return fastest_t;
    }

    public double getAverageSpeed() {
        double total = 0;
        for (Transport t : fleet) {
            total += t.getMaxSpeed();
        }
        double average = total / fleet.size();
        return average;
    }

    public void printOnlyOverSpeed(int minSpeed) {
        // ลองทำเล่นๆ เรียก fastest transport ใน method
        Transport fastest = getFastest();
        System.out.println(String.format("Fastest Transport is : %s", fastest.getInfo()));   

        for (Transport t : fleet) {
            if (t.getMaxSpeed() > minSpeed) {
                System.out.println(t.getInfo());
            }

        }
    }       

    public void printGroupedByType() {
        System.out.println("\n");
        System.out.println("--- Bus ---");
        for (Transport t : fleet) {
            if (t.getType().equals("Bus")) {
                System.out.println(t.getInfo());
            }
        }
        System.out.println("\n");
        System.out.println("--- Train ---");
        for (Transport t : fleet) {
            if (t.getType().equals("Train")) {
                System.out.println(t.getInfo());
            }
        }
        System.out.println("\n");
        System.out.println("--- Taxi ---");
        for (Transport t : fleet) {
            if (t.getType().equals("Taxi")) {
                System.out.println(t.getInfo());
            }
        }

    }
}

