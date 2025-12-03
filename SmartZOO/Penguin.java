package SmartZOO;

public class Penguin extends Animal implements Walkable, Swimable {
    private double wingLength;

    public Penguin(String name, int age, double penguinWingLength) {
        super(name, age);
        wingLength = penguinWingLength;
    }

    public double getWingLength() {
        return wingLength;
    }

    @Override
    public String getType() {
        return "Penguin";
    }

    @Override
    public void makeSound() {
        System.out.println("Honk!");
    }

    @Override
    public void walk() {
        System.out.println("Penguin is waddling");
    }

    @Override
    public void swim() {
        System.out.println("Penguin is swimming");
    }
    
    @Override
    public String getInfo() {
        return String.format("Type: %s, Name: %s, Age: %s, Winglength: %s ", getType(), getName(), getAge(), wingLength);
    }
}
