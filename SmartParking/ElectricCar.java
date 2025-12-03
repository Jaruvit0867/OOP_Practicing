package SmartParking;

public class ElectricCar extends Vehicle implements Reservable, ElectricChargable {
    private String reservedSlot;
    private boolean charging;
    private double chargingFees;

    public ElectricCar(String licensePlate, String ownerName, int entryTime) {
        super(licensePlate, ownerName, entryTime);
    }

    @Override
    public String getVehicleType() {
        return "ElectricCar";
    }

    @Override 
    public void startCharging() {
        if (charging == false) {
            charging = true;
        }
    }

    @Override
    public void stopCharging() {
        charging = false;
    }

    @Override
    public boolean isCharging() {
        return charging;
    }

    @Override
    public double getChargingFee(int hours) {
        double chargingFees = hours * 20;
        return chargingFees;
    }

    @Override
    public double calculateParkingFee(int hours) {
        double fees = hours * 30;
        return fees;
    }

    @Override
    public boolean canReserve() {
        if (reservedSlot == null) {
            return true;
        } else {
            return false;
        }
    }

    @Override 
    public void reserve(String slot) {
        reservedSlot = slot;
    }

    @Override
    public String getReservedSlot() {
        return reservedSlot;
    }


}
