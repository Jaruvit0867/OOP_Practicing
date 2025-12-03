package exception_handling_prac;

public class Main {
    public static void main(String[] args) {
        try {
            double result = MathUtil.safeDivide(10, 0);
            System.out.println(result);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Operation finished");
        }

    }
}
