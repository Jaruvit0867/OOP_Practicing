package exception_prac2;

import java.util.*;

public class MeetingRoom {
    private String roomName;
    private int maxCapacity;
    private List<String> guests;
 
    public MeetingRoom(String roomName, int maxCapacity) {
        if (maxCapacity <= 0) {
            throw new IllegalArgumentException("Max capacity cannot be 0 or negative");
        }
        if (roomName == null || roomName.trim().equals("")) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.roomName = roomName;
        this.maxCapacity = maxCapacity;
        this.guests = new ArrayList<>();
    }

    public void addGuest(String name) throws RoomFullException{
        BookingValidator.validateGuestName(name);
        BookingValidator.validateCapacity(guests.size(), maxCapacity);
        guests.add(name);
    }

    public int getCurrentCount() {
        return guests.size();
    }


}
