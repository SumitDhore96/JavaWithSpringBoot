public class SimpleInterest {
    public static void main(String[] args) {
        double principal = 10000.0;
        double rate = 5.5;
        double time = 2.0;

        double simpleInterest = (principal * rate * time) / 100.0;

        System.out.println("Principal: " + principal);
        System.out.println("Rate: " + rate + "%");
        System.out.println("Time: " + time + " years");
        System.out.println("Simple Interest: " + simpleInterest);
    }
}