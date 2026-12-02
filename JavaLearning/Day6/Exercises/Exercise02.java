import java.util.Scanner;
public class Exercise02 {
    public static void main(String[] args) {
        
        float marks = readMarks("Enter the marks between 0-100:");
        System.out.println("Marks :" +marks);
       
    }

    public static float readMarks(String Message){
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println(Message);
            float num = sc.nextFloat();
            if(num<=100 && num>0){
                return num;
            }
            else{
                System.out.println("Invalid input!!!");
            }
        }
    } 
}
