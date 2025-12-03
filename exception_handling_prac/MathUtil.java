package exception_handling_prac;

public class MathUtil {
    public static double safeDivide(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("cannot divide by zero");
        }
        else {
            return a / b;
        }
    }
}