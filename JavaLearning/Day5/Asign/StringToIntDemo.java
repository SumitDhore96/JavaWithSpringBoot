package Day5.Asign;

public class StringToIntDemo {
    public static void main(String arg[]){
        String input = "45B";

        try {
            int num = Integer.parseInt(input);
            System.out.println("Converted integer: " + num);
        } catch (NumberFormatException e) {
            System.out.println("Invalid numeric input! Please provide digits only.");
        }
    }
}