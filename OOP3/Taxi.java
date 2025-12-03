package OOP3;

public class Taxi extends Transport{
    private String driverName;
    
    public Taxi(String id, int maxSpeed, String taxiDriverName) {
        super(id, maxSpeed);
        driverName = taxiDriverName;
    }

    @Override
    public String getType() {
        return "Taxi";
    }

    @Override
    public String getInfo() {
        return String.format("[Taxi] ID: %s, Driver: %s, Max Speed: %s", getId(), driverName, getMaxSpeed());
    }
    
}
