package Abstract_Interface_PRAC;

public class Duck implements Swimable, Walkable {
    private String name;

    public Duck(String duckName) {
        name = duckName;
    }

    public String getName() {
        return name;
    }
    
    @Override
    public void walk() {
        System.out.println("Duck is walking");
    }

    @Override
    public void swim() {
        System.out.println("Duck is Swimming");
    }

    public void makeSound() {
        System.out.println("Quack");
    }
}
