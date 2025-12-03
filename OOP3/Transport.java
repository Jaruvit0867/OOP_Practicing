package OOP3;

public class Transport {
    private String id;
    private int maxSpeed;

    public Transport(String transportId, int transportMaxSpeed) {
        id = transportId;
        maxSpeed = transportMaxSpeed;
    }

    public String getId() {
        return id;
    }

    public int getMaxSpeed() {
        return maxSpeed;
    }

    public String getType() {
        return "Generic Transport";
    }

    public String getInfo() {
        return String.format("ID: %s, Type: %s, Max Speed: %s", id, getType(), maxSpeed);
    }
}
