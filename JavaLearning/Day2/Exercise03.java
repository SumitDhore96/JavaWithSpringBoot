// Simple Menu using Switch

import java.util.Scanner;

class Exercise03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Select your choice:");
        System.out.println("1. Home");
        System.out.println("2. About");
        System.out.println("3. Help");
        
        int choice = Integer.parseInt(sc.nextLine());
        
        switch(choice){
            case 1:
                System.out.println("Welcome to Home Page");
                break;
            case 2:
                System.out.println("Welcome to About Page");
                break;
            case 3:
                System.out.println("Welcome to Help Page");
                break;
            default:
                System.out.println("Invalid choice");
        }
    }
}
