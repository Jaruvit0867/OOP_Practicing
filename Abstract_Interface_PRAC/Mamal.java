package Abstract_Interface_PRAC;

public abstract class Mamal {
    private String name;
    private int age;

    public Mamal(String mamalName, int mamalAge) {
        name = mamalName;
        age = mamalAge;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    abstract void makeSound();
}
