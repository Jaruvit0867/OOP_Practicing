package prac_Inheritance2;

public class Vehicle {
    private String brand;
    private int maxSpeed;

    public Vehicle(String vehicleBrand, int vehicleMaxSpeed) {
        brand = vehicleBrand;
        maxSpeed = vehicleMaxSpeed;
    }

    public String getBrand() {
        return brand;
    }

    public int getMaxSpeed() {
        return maxSpeed;
    }

    public void describe() {
        System.out.println(String.format("Brand: %s, Max Speed: %s", brand, maxSpeed));
    }

    public int getPowerScore() {
        return maxSpeed;
    }
}
