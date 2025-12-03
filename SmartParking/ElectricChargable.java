package SmartParking;

public interface ElectricChargable {

    void startCharging();

    void stopCharging();

    double getChargingFee(int hours);

    boolean isCharging();
}
