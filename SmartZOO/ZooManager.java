package SmartZOO;

import java.util.*;

public class ZooManager {
    private List<Animal> animals;

    public ZooManager() {
        animals = new ArrayList<>();
    }

    public void addAnimal(Animal a) {
        animals.add(a);
    }

    public void printAll() {
        for (Animal a : animals) {
            System.out.println("\n");
            System.out.println("-----------");
            System.out.println(a.getName());
            System.out.println(a.getAge());
            System.out.println(a.getType());
            a.makeSound();
        }
    }

    public int countByType(String type) {
        int count = 0;
        for (Animal a : animals) {
            if (a.getType().equals(type)) {
                count += 1;
            }
        }
        return count;
    }

    public void printAllWalkable() {
        System.out.println("\n---- All Walkable Animal ----");
        for (Animal a : animals) {
            if (a instanceof Walkable) {
                System.out.println(String.format(a.getInfo()));
            }
        }
        System.out.println("---------------------------\n");
    }

    public void printAllSwimable() {
        System.out.println("\n---- All Swimable Animal ----");
        for (Animal a : animals) {
            if (a instanceof Swimable) {
                System.out.println(String.format(a.getInfo()));
            }
        }
        System.out.println("---------------------------\n");
    }

    public void printAllFlyable() {
        System.out.println("\n---- All Flyable Animal ----");
        for (Animal a : animals) {
            if (a instanceof Flyable) {
                System.out.println(String.format(a.getInfo()));
            }
        }
        System.out.println("---------------------------\n");
    }

    public Animal getOldest() {
        Animal oldest = animals.get(0);
        for (Animal a : animals) {
            if (a.getAge() > oldest.getAge()) {
                oldest = a;
            }
        }
        return oldest;
        
    }

    public Map<String, Integer> groupCountByType() {
        Map<String, Integer> myMap = new HashMap<>();
        for (Animal a : animals) {
            if (myMap.containsKey(a.getType())) {
                myMap.put(a.getType(), myMap.get(a.getType()) + 1);
            }
            else {
                myMap.put(a.getType(), 1);
            }
        }
        return myMap;
    }
}
