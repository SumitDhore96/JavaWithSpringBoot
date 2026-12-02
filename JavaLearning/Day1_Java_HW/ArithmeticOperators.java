public class ArithmeticOperators {
    public static void main(String[] args) {
        int a = 15;
        int b = 4;

        System.out.println("Addition (a + b): " + (a + b));
        System.out.println("Subtraction (a - b): " + (a - b));
        System.out.println("Multiplication (a * b): " + (a * b));
        System.out.println("Division (a / b): " + (a / b));
        System.out.println("Modulus / Remainder (a % b): " + (a % b));

        a++;
        System.out.println("Increment (a++): " + a);

        b--;
        System.out.println("Decrement (b--): " + b);
    }
}