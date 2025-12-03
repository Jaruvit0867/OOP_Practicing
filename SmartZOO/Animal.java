package SmartZOO;

public abstract class Animal {
    private String name;
    private int age;

    public Animal(String animalName, int animalAge) {
        name = animalName;
        age = animalAge;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    abstract void makeSound();

    abstract String getType();

    abstract String getInfo();
}
