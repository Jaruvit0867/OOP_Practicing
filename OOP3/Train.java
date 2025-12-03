package OOP3;

public class Train extends Transport {
    private int carriages;

    public Train(String id, int maxSpeed, int trainCarriages) {
        super(id, maxSpeed);
        carriages = trainCarriages;
    }

    @Override
    public String getType() {
        return "Train";
    }

    @Override
    public String getInfo() {
        return String.format("[Train] ID: %s, Carriages: %s, Max Speed: %s", getId(), carriages, getMaxSpeed());
    }

}
