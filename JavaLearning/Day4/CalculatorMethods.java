package Day4;

public class CalculatorMethods {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        System.out.println("Addition: " + calc.add(20,5));
        System.out.println("Subtraction: " + calc.subtract(20,5));
        System.out.println("Multiplication: " + calc.multiply(20,5));
        System.out.println("Division: " + calc.divide(20,5));
        System.out.println("Division by Zero: " + calc.divide(20,0));

    }
}
    class Calculator{
        double add(double a, double b){
            return a+b;
        }
        double subtract(double a, double b){
            return a-b;
        }
        double multiply(double a, double b){
            return a*b;
        }
        double divide(double a, double b){
            if (b==0){
                System.out.println("Division by ZERO");
                return 0;
            }
            else{
                return a/b;
            }
        }
    }