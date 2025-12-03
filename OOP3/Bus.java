package OOP3;

public class Bus extends Transport{
    private int seats;

    public Bus(String id, int maxSpeed, int busSeats){
        super(id, maxSpeed);
        seats = busSeats;
    }

    @Override
    public String getType() {
        return "Bus";
    }

    @Override
    public String getInfo() {
        return String.format("[Bus] ID: %s, Seats: %s, Max Speed: %s", getId(), seats, getMaxSpeed());
    }
}
