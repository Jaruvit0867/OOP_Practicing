package exception_prac2;

public class BookingValidator {
    public static void validateGuestName(String name) {
        if (name == null ||name.trim().equals("")) {
            throw new IllegalArgumentException("Name can't be empty");
        }
    }

    public static void validateCapacity(int current, int max) throws RoomFullException{
        if (current >= max) {
            throw new RoomFullException("Room is already full");
        }
    }
}
