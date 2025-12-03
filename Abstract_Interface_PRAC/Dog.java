package Abstract_Interface_PRAC;

public class Dog extends Mamal implements Walkable {

    public Dog(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println("Woof!");
    }

    @Override
    public void walk() {
        System.out.println("Dog is walking");
    }
}
