package SmartParking;

public class InvalidVehicleDataException extends IllegalArgumentException {
    public InvalidVehicleDataException(String msg) {
        super(msg);
    }
}
