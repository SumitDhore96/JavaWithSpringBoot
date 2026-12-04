package Day5;

public class DivisionCalculator {
    public static void main(String[] args) {
        int a = 20;
        int b = 0;

        try {
            int quotient = a / b;
            System.out.println("Quotient: " + quotient);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero. Please use a non-zero denominator.");
        }
    }
}