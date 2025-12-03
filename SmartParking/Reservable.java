package SmartParking;

public interface Reservable {

    boolean canReserve();

    void reserve(String slot);

    String getReservedSlot();
    
}
