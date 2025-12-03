package SmartZOO;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Lion l1 = new Lion("Noot", 7, 20);
        Lion l2 = new Lion("Pepo", 8, 17);

        Penguin p1 = new Penguin("Matcha", 5, 30);
        Penguin p2 = new Penguin("Goldy", 2, 14);
        Penguin p3 = new Penguin("John", 2, 17);

        Bat b1 = new Bat("Knight", 2, 5);

        ZooManager z1 = new ZooManager();
        z1.addAnimal(l1);
        z1.addAnimal(l2);
        z1.addAnimal(p1);
        z1.addAnimal(p3);
        z1.addAnimal(b1);
        z1.addAnimal(p2);

        z1.printAll();
        z1.printAllWalkable();
        z1.printAllSwimable();
        z1.printAllFlyable();

        Animal oldest = z1.getOldest();
        System.out.println(String.format("Oldest Animal is: %s, Name: %s, Age: %s", oldest.getType(), oldest.getName(), oldest.getAge()));

        Map<String, Integer> animalGroup = z1.groupCountByType();
        for (String type: animalGroup.keySet()) {
            int count = animalGroup.get(type);
            System.out.println(String.format("Animal type: %s, count: %s", type, count));
        }

        
    }
}
