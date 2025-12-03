package HashMap_Prac;

import java.util.*;


public class Main {
    public static void main(String[] args) {
        /*
        String[] months = {"Jan","Feb","Mar","Jan","Feb","Jan"};
        int[] sales =  {  50 ,  20 ,  10 ,  20 ,  10 ,  30 };
        Map<String, Integer> map1 = new HashMap<>();
        for (int count = 0; count < months.length; count++) {
            if (map1.containsKey(months[count])) {
                map1.put(months[count], map1.get(months[count]) + sales[count]);
            }
            else {
                map1.put(months[count], sales[count]);
            }
        }
        System.out.println(map1);
        

       Map<String, Integer> map1 = new HashMap<>();
        map1.put("Tom", 75);
        map1.put("Mew", 88);
        map1.put("Jane", 65);
        map1.put("Beam", 92);

        int top = 0;
        for (String key : map1.keySet()) {
            if (map1.get(key) > top) {
                top = map1.get(key);
            }
        }
        for (String key: map1.keySet()) {
            if (map1.get(key) == top) {
                System.out.println(String.format("Top Student is: %s, score: %s", key, map1.get(key)));
            }
        }
        */
        Map<String, Integer> map1 = new HashMap<>();
        map1.put("apple", 50);
        map1.put("milk", 12);
        map1.put("water", 5);
        map1.put("candy", 3);
        map1.put("banana", 20);

        List<String> removeItem = new ArrayList<>();
        for (String key : map1.keySet()) {
            if (map1.get(key) < 10) {
                removeItem.add(key);
            }
        }

        for (String item : removeItem) {
            map1.remove(item);
        }

        System.out.println(map1);
    }
}
