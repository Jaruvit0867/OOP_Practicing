package SmartZOO;

public class Bat extends Animal implements Flyable{
    private int echolocationLevel;

    public Bat(String name, int age, int batEcholocationLevel) {
        super(name, age);
        echolocationLevel = batEcholocationLevel;
    }

    public int getEcholocationLevel() {
        return echolocationLevel;
    }

    @Override
    public String getType() {
        return "Bat";
    }

    @Override
    public void makeSound() {
        System.out.println("Screech!");
    }

    @Override
    public void fly() {
        System.out.println("Bat is flying");
    }

    @Override
    public String getInfo() {
        return String.format("Type: %s, Name: %s, Age: %s, Echolevel: %s ", getType(), getName(), getAge(), echolocationLevel);
    }
}
