package prac_Inheritance1;

public class Main {
    public static void main (String[] args) throws Exception{
        Animal a1 = new Cat("Street", 5, "Grey");
        Cat c1 = new Cat("Darkness", 2, "Black");
        Dog d1 = new Dog("Brownie", 5, "Pug");

        System.out.println(c1.meow());
        System.out.println(d1.bark());

        // System.out.println(a1.meow()); error เพราะ Object แมวตัวนี้สร้างจาก Class Animal เลยเรียก Method ของ Class Cat ไม่ได้
        a1.describe();
        d1.describe();
        c1.describe();
    }
    
}
