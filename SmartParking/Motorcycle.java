package SmartParking;

public class Motorcycle extends Vehicle {
    public Motorcycle(String licensePlate, String ownerName, int entryTime) {
        super(licensePlate, ownerName, entryTime);
    }

    @Override
    public double calculateParkingFee(int hours) {
        double fees = hours  * 10;
        return fees;
    }

    @Override
    public String getVehicleType() {
        return "Motorcycle";
    }
}
