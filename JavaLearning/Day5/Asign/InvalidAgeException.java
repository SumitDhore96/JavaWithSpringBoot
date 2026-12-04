package Day5.Asign;

public class InvalidAgeException {
    public static void main(String arg[]){
        try {
            validateAge(15);
        } catch (InvalidAgeException8 e) {
            System.out.println("Validation Error: " + e.getMessage());
        }
    }

    static void validateAge(int age) throws InvalidAgeException8{
        if(age < 18){
            throw new InvalidAgeException8("Age " + age + " is not allowed. Must be 18 or older.");
        }
        System.out.println("Age verified: " + age);
    }
}

class InvalidAgeException8 extends Exception{
    InvalidAgeException8(String msg){
        super(msg);
    }
}