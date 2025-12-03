package SmartParking;

import java.util.*;

public class ParkingValidator {
    public static void validateNotEmpty(String value, String fieldName) throws InvalidVehicleDataException{
        if (value == null || value.trim().equals("")) {
            throw new InvalidVehicleDataException(fieldName + " Cannot be empty");
        }
    }

    public static void validateEntryTime(int hour) throws InvalidVehicleDataException {
        if (hour < 0 || hour > 23) {
            throw new InvalidVehicleDataException("Hour can only between 1-23");
        }
    }

    public static void validateUniquePlate(List<Vehicle> list, String plate) throws ParkingException {
        for (Vehicle v : list) {
            if (v.getLicensePlate().equals(plate)) {
                throw new ParkingException("Duplicate License plate: " + plate);
            }
        }
    }
}
