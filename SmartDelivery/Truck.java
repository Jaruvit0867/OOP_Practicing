package SmartDelivery;

public class Truck extends Transport implements Drivable{
    private int wheels;

    public Truck(String id, int maxSpeed, double capacity, int truckWheels) {
        super(id, maxSpeed, capacity);
        wheels = truckWheels;
    }

    public int getWheels() {
        return wheels;
    }

    @Override
    public double getDeliveryScore() {
        return (getCapacity() * 2) + (getMaxSpeed() * 0.3);
    }

    @Override
    public String getType() {
        return "Truck";
    }

    @Override
    public String getInfo() {
        return String.format("Type: %s, ID: %s, Maxspeed: %s, Capacity: %s, Truck Wheels: %s",getType(), getId(), getMaxSpeed(), getCapacity(), wheels);
    }

    @Override
    public void drive() {
        System.out.println("----Road Transport----");
    }
}
