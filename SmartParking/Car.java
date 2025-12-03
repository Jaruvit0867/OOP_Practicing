package SmartParking;

public class Car extends Vehicle implements Reservable {
    private String reservedSlot;

    public Car(String licensePlate, String ownerName, int entryTime) {
        super(licensePlate, ownerName, entryTime);
    }

    @Override double calculateParkingFee(int hours) {
        double fees = hours * 30;
        return fees;
    }
    
    @Override String getVehicleType() {
        return "Car";
    }

    @Override 
    public boolean canReserve() {
        if(reservedSlot == null) {
            return true;
        }
        else {
            return false;
        }
    }

    @Override 
    public void reserve(String slot) {
        if (canReserve() == true) {
            reservedSlot = slot;
        }
    }

    @Override
    public String getReservedSlot() {
        return reservedSlot;
    }
}
