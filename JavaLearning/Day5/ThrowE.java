package Day5;

public class ThrowE {
    public static void main(String[] args) {
        int age = 5;

        if (age < 10) {
            throw new IllegalArgumentException("Age must be 10 or above");
        }
        System.out.println("Valid age: " + age);
    }
}