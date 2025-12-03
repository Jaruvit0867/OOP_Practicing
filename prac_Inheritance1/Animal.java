package prac_Inheritance1;

public class Animal {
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

    public void describe() {
        System.out.println(String.format("Animalname: %s age: %s", name, age));
    }
}
