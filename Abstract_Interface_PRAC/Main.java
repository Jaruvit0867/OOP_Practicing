package Abstract_Interface_PRAC;

public class Main {
    public static void main(String[] args){
        System.out.println("----------\n");
        Walkable w1 = new Dog("Coco", 4);
        w1.walk();
        ((Dog)w1).makeSound();
        System.out.println("----------\n");

        Swimable s1 = new Dolphin("Net", 5);
        s1.swim();
        ((Dolphin)s1).makeSound();
        System.out.println("----------\n");

        Duck d1 = new Duck("Amy");
        d1.swim();
        d1.walk();
        d1.makeSound();
        System.out.println("----------\n");
    }
    
}
