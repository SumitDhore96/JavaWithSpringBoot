import java.util.Scanner;

public interface UserInputDemo {
    public static void main(String srgs[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your full name : ");
        String name = sc.nextLine();

        System.out.println("Enter your age : ");
        int age = sc.nextInt();

        System.out.println("Enter your percentage: ");
        double percentage = sc.nextDouble();

        System.out.println("-----------------------------------");
        
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Percentage: " + percentage);
    }
}
