package Day5;

public class ParseNumber {
    public static void main(String[] args){
        String input = "12A";
        try{
            int number = Integer.parseInt(input);
            System.out.println(number);
        }
        catch(NumberFormatException e){
            System.out.println("Please Provide Digits Only");
        }
        finally{
            System.out.println("Input Processing Finished");
        }
    }
}
