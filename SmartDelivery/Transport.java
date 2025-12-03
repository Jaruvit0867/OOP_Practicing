package SmartDelivery;

public abstract class Transport {
    private String id;
    private int maxSpeed;
    private double capacity;

    public Transport(String transportId, int transportMaxSpeed, double transportCapacity) {
        id = transportId;
        maxSpeed = transportMaxSpeed;
        capacity = transportCapacity;
    }

    public String getId() {
        return id;
    }

    public int getMaxSpeed() {
        return maxSpeed;
    }

    public double getCapacity() {
        return capacity;
    }

    abstract String getInfo();

    abstract String getType();

    public double getDeliveryScore() {
        return (maxSpeed * 0.5) + (capacity * 1.5);
    }

}
