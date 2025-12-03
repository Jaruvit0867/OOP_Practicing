package SmartParking;

public abstract class Vehicle {
    private String licensePlate;
    private String ownerName;
    private int entryTime;

    public Vehicle(String licensePlate, String ownerName, int entryTime) throws InvalidVehicleDataException {
        ParkingValidator.validateNotEmpty(licensePlate, "licensePlate");
        ParkingValidator.validateNotEmpty(ownerName, "ownerName");
        ParkingValidator.validateEntryTime(entryTime);
        
        this.licensePlate = licensePlate;
        this.ownerName = ownerName;
        this. entryTime = entryTime;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public int getEntryTime() {
        return entryTime;
    }

    abstract double calculateParkingFee(int hours);

    abstract String getVehicleType();

    public String getInfo() {
        return String.format("[%s] %s, Owner: %s", licensePlate, getVehicleType(), ownerName);
    }


}
