package SmartDelivery;

public class Drone extends Transport implements Flyable {
    private int batteryLife;

    public Drone(String id, int maxSpeed, double capacity, int droneBatteryLife) {
        super(id, maxSpeed, capacity);
        batteryLife = droneBatteryLife;
    }

    public int getBatteryLife() {
        return batteryLife;
    }

    @Override
    public void fly() {
        System.out.println("----Air Transport---");
    }

    @Override
    public double getDeliveryScore() {
        return (getMaxSpeed() * 0.7) + (batteryLife * 1.2);
    }

    @Override
    public String getInfo() {
        return String.format("Type: %s, ID: %s, Maxspeed: %s, Capacity: %s, Batterylife: %s", getType(), getId(), getMaxSpeed(), getCapacity(), batteryLife);
    }

    @Override
    public String getType() {
        return "Drone";
    }
}
