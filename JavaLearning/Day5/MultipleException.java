package Day5;

public class MultipleException {
    public static void main(String[] args) {
        try{
            int [] values = {10,20};
            System.out.println(values [1]);
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid Array Position.");
        }
        catch (Exception e){
            System.out.println("Some Other Problem Occured");
        }
    }
}