import java.util.Scanner;
public class Exercise07 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the Number:");
    try{
        String input = sc.nextLine().trim();
        int num = Integer.parseInt(input);
        System.out.println("String: "+input);
        System.out.println("Integer: "+num);
        }catch(Exception e){
            System.out.println("Error: "+e);
            System.out.println("Please enter valid number");
        }
 
    }
}
