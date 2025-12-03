package Abstract_Interface_PRAC;

public class Dolphin extends Mamal implements Swimable {
    public Dolphin(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println("Click - Click");
    }
    
    @Override
    public void swim() {
        System.out.println("Dolphin is Swimming");
    }
}
