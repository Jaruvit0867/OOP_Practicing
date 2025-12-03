package for_loop_exe5_lvl3;
import java.io.File;
import java.util.*;

public class ReadFile {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("prices.txt"));
        List<Integer> prices = new ArrayList<>();
        
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            int num = Integer.parseInt(line);
            prices.add(num);
        }
        sc.close();

        int maxNum = Collections.max(prices);
        int minNum = Collections.min(prices);
        int total = 0;
        int count = 0;

        for (int price : prices) {
            total += price;
        }

        double average = (double) total / prices.size();

        for (int price : prices) {
            if (price > 100){
                count += 1;
            }
        }

        System.out.println(String.format("Max: %s", maxNum));
        System.out.println(String.format("Min: %s", minNum));
        System.out.println(String.format("Sum: %s", total));
        System.out.println(String.format("Average: %.2f", average));
        System.out.println(String.format("Count > 100: %s", count));
    }
    
}
