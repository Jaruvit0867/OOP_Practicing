package SmartParking;

import java.util.*;

public class ParkingManager {
    private List<Vehicle> vehicles;

    public ParkingManager() {
        vehicles = new ArrayList<>();
    }

    public void addVehicle(Vehicle v) throws ParkingException {
        ParkingValidator.validateUniquePlate(vehicles, v.getLicensePlate());
        vehicles.add(v);
    }

    public double checkout(String licensePlate, int exitTime) {
        int totalTime = 0;
        double fees = 0;
        for (Vehicle v : vehicles) {
            if (v.getLicensePlate().equals(licensePlate)) {
                if (v instanceof ElectricChargable) {
                    totalTime = exitTime - v.getEntryTime();
                    fees = v.calculateParkingFee(totalTime) + ((ElectricChargable)v).getChargingFee(totalTime);
                    vehicles.remove(v);
                    return fees;
                }
                else {
                    totalTime = exitTime - v.getEntryTime();
                    fees = v.calculateParkingFee(totalTime);
                    vehicles.remove(v);
                    return fees;
                }
            } 
        }
        return fees;
    }

    public void reservedSlot(String licensePlate, String slot) throws ParkingException {;
        for (Vehicle v : vehicles) {
            if (v.getLicensePlate().equals(licensePlate)) {
                if (v instanceof Reservable) {
                    if (((Reservable)v).getReservedSlot() == null) {
                        ((Reservable)v).reserve(slot);
                    }
                    else {
                        ParkingValidator.validateUniquePlate(vehicles, licensePlate);
                    }
                    
                }
            }
        }
    }

    public List<Vehicle> getElectricVehicles() {
        List<Vehicle> electricVehiclesList = new ArrayList<>();
        for (Vehicle v : vehicles) {
            if (v.getVehicleType().equals("ElectricCar")) {
                electricVehiclesList.add(v);
            }
        }
        return electricVehiclesList;
    }

    public Map<String, Integer> countByType() {
        Map<String, Integer> mapType = new HashMap<>();
        for (Vehicle v : vehicles) {
            if (mapType.containsKey(v.getVehicleType())) {
                mapType.put(v.getVehicleType(), mapType.get(v.getVehicleType()) + 1);
            }
            else {
                mapType.put(v.getVehicleType(), 1);
            }
        }
        return mapType;
    }

    public double getTotalFees(int currentTime) {
        double total = 0;
        for (Vehicle v : vehicles) {
            int hours = currentTime - v.getEntryTime();
            total += v.calculateParkingFee(hours);
        }
        return total;
    }
}
