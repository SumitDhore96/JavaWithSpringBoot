package Day2;

import java.util.Scanner;
import java.*;
public class SwitchCase {
    public static void main(String[] args) {
        int a=20;
        int b=30;
        System.out.println("1: Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");

        Scanner cScanner= new Scanner(null);
        Scanner choice= cScanner;
        switch (choice) {
            case "1":
                System.out.println(a+b);
                break;

            case "2":
                System.out.println(a-b);
                break;
            
            case "3":
                System.out.println(a*b);
            
            case "4":
                System.out.println(a/b);
                break;

            default:
            System.out.println("Please select valid choice..");
                break;
        }
    }
    
}
