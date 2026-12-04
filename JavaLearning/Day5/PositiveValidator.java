package Day5;

public class PositiveValidator {
    public static void main(String arg[]){
        try {
            checkPositive(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }

    static void checkPositive(int num){
        if(num <= 0){
            throw new IllegalArgumentException("Number must be positive (greater than 0)");
        }
        System.out.println("Valid positive number: " + num);
    }
}