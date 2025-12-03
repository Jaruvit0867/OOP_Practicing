package OOP3;

public class Main {
    public static void main(String[] args) {
        Bus b1 = new Bus("205", 120, 20);
        Bus b2 = new Bus("78", 140, 24);
        Bus b3 = new Bus("44", 125, 20);

        Train t1 = new Train("333", 160, 5);
        Train t2 = new Train("212", 170, 4);

        Taxi taxi1 = new Taxi("CD201", 180, "Jaruvit.S");
        Taxi taxi2 = new Taxi("PO900", 190, "Orange.S");

        FleetManager f1 = new FleetManager();
        f1.addTransport(b1);
        f1.addTransport(b2);
        f1.addTransport(b3);
        f1.addTransport(t1);
        f1.addTransport(t2);
        f1.addTransport(taxi1);
        f1.addTransport(taxi2);

        f1.printAll();
        System.out.println(String.format("Bus count : %s", f1.countByType("Bus")));

        Transport fastest = f1.getFastest();
        System.out.println(String.format("Fastest: %s, Type: %s", fastest.getId(), fastest.getType()));

        f1.printOnlyOverSpeed(150);

        f1.printGroupedByType();
    }
    
}
