package Day5;

public class AgeValid {
    public static void main(String[] args) {
        try {
            verify(16);
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }

    static void verify(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Minimum age is 18");
        }
        System.out.println("Eligible");
    }
}

class InvalidAgeException extends Exception {
    InvalidAgeException(String message) {
        super(message);
    }
}