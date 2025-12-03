package prac_Inheritance1;

public class Cat extends Animal{
    private String color;

    public Cat (String name, int age, String catColor) {
        super(name,age);
        color = catColor;
    }

    public String meow() {
        return "meow";
    }
 
    @Override
    public void describe() {
        System.out.println(String.format("My cat info, name: %s, age: %s, color: %s", getName(), getAge(), color));
    }
}
