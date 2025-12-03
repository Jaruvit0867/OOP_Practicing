package OOP1;

public class Person {
    private String name;
    private int age;

    public Person(String personName, int personAge) {
        name = personName;
        age = personAge;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void describe() {
        System.out.println(String.format("Person: %s, Age: %s", name, age));
    }
}
