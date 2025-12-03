package prac_Inheritance2;

public class Car extends Vehicle {
    private int seats;

    public Car(String brand, int maxSpeed, int carSeats) {
        super(brand, maxSpeed);
        seats = carSeats;
    }

    public int getSeats() {
        return seats;
    }
    
    public String honk() {
        return "Beep!";
    }
    
    @Override
    public void describe() {
        System.out.println(String.format("Car - Brand: %s, Seats: %s, Max Speed: %skm/h", getBrand(), seats, getMaxSpeed()));
    }
    
    @Override
    public int getPowerScore() {
        return seats * getMaxSpeed();
    }
    
}
