package Day5;

public class Inheritance2 {
    public static void main(String[] args) {
        int res = 0;
        Base obj = new Base();
        res = obj.num2;
        System.out.println(res);
        
    }
} 

class Base{
   protected int num1 = 10;
    int num2 = 15;

    void display(){
        System.out.println("Inside display");
    }

    void fun(){
        System.out.println("Inside Fun");
    }
}

class Derived extends Base{
    int num3 = 30;
    int num4 = 50;

    void display(){
        System.out.println("Inside display2" );
    }

    void fun(){
        System.out.println("Inside Fun2");
    }
}