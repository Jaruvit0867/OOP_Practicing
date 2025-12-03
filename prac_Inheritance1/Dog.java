package prac_Inheritance1;

public class Dog extends Animal{
    private String breed;

    public Dog(String name, int age, String dogBreed) {
        super(name, age);
        breed = dogBreed;
    }
    
    public String bark() {
        return "Bark";
    }

    @Override
    public void describe() {
        System.out.println(String.format("My dog info, name: %s, age: %s, breed: %s", getName(), getAge(), breed));
    }
}
