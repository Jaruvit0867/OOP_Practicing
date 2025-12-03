package prac_Inheritance2;

public class Motorcycle extends Vehicle {
    private int engineCC;

    public Motorcycle(String brand, int maxSpeed, int numEngineCC) {
        super(brand, maxSpeed);
        engineCC = numEngineCC;
    }

    public String rev() {
        return "Vroom!!";
    }

    @Override
    public void describe() {
        System.out.println(String.format("Motorcycle - Brand: %s, CC: %s, Max Speed: %s", getBrand(), engineCC, getMaxSpeed()));
    }
    
    @Override
    public int getPowerScore() {
        return engineCC + getMaxSpeed();
    }
}   
