package Day4;

public class Addition {
    public static void main(String[] args) {
        int sum = 0;
        Arithmetic obj = new Arithmetic();
        sum = obj.addition(10, 20);

        System.out.println("Addition os two numbers is : " + sum);
    }
    
    
}

class Arithmetic{
    int multiply = 1;
    Arithmetic(){
        System.out.println("Inside Default consructor");
    }
 Arithmetic(int x, int y){
    System.out.println("Inside Parameterised consructor");
 }   
    int addition(int a, int b){
        return a+b;
    }
}
