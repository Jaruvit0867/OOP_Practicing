package SmartZOO;

public class Lion extends Animal implements Walkable {
    private int maneSize;

    public Lion(String name, int age, int lionManeSize) {
        super(name, age);
        maneSize = lionManeSize;
    }

    public int getManeSize() {
        return maneSize;
    }

    @Override
    public String getType() {
        return "Lion";
    }

    @Override
    public void makeSound() {
        System.out.println("Roar!");
    }

    @Override
    public void walk() {
        System.out.println("Lion is walking");
    }

    @Override
    public String getInfo() {
        return String.format("Type: %s, Name: %s, Age: %s, Manesize: %s ", getType(), getName(), getAge(), maneSize);
    }
    
}
