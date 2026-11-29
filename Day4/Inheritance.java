class Base{
    int num1 = 10;
    protected int num2 = 20;

    void display(){
        System.out.println("Inside display");
    }

    void fun(){
        System.out.println("Inside fun");
    }
}

class Derived extends Base{
    int num2 = 20;
    int num3 = 43;

    void display2(){
        System.out.println("Inside display2");
    }

    void fun2(){
        System.out.println("Inside fun2");
    }
}

public class Inheritance {
    public static void main(String[] args) {
       Derived obj = new Derived();
       int res2 = obj.num2;
       obj.display();
       obj.fun();
       obj.display2();
       obj.fun2();
        
    }
}
