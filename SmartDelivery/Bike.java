package SmartDelivery;

public class Bike extends Transport implements Drivable{
    private boolean isElectric;

    public Bike(String id, int maxSpeed, double capacity, boolean bikeIsElectric) {
        super(id, maxSpeed, capacity);
        isElectric = bikeIsElectric;
    }

    public boolean getIsElectric() {
        return isElectric;
    }

    @Override
    public double getDeliveryScore() {
        return getMaxSpeed() + (isElectric ? 20 : 0);
    }

    @Override
    public String getType() {
        return "Bike";
    }

    @Override
    public String getInfo() {
        return String.format("Type: %s, ID: %s, Maxspeed: %s, Capacity: %s, Is Bike Electric?: %s", getType(), getId(), getMaxSpeed(), getCapacity(), isElectric);
    }

    @Override
    public void drive() {
        System.out.println("----Road Transport----");
    }
}
