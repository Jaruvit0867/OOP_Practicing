package for_loop_exe4_lvl3;
import java.util.*;
import java.io.File;

public class FileRead {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("matrix.txt"));
        List<Integer> numbers = new ArrayList<>();
        
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            String[] nums = line.split(" ");
            for (String num : nums) {
                int value = Integer.parseInt(num);
                numbers.add(value);
            }
            
        }
        sc.close();
        int maxNum = Collections.max(numbers);
        int minNum = Collections.min(numbers);
        int total = 0;

        for (int num : numbers) {
            total += num;
        }

        double average = (double) total / numbers.size();

        System.out.println(String.format("Max: %s", maxNum));
        System.out.println(String.format("Min: %s", minNum));
        System.out.println(String.format("Sum: %s", total));
        System.out.println(String.format("Average: %.2f", average));


    }
}
