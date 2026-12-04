package Day5;

public class Superr {
    public static void main(String[] args) {
        Derived obj = new Derived(10,20,30,40);
        obj.Display();
    }
}

class Base{
    Base(){
        System.out.println("Inside Base Default Constructor");
    }

    Base(int x, int y){
        System.out.println("Inside base parameterised constructor");
    }
    void Display(){
        System.out.println("Inside display");
    }
}

class Derived extends Base{
    Derived(){
        System.out.println("Inside Derived Default Constructor");
    }

    Derived(int x, int y, int z, int w){
        super(x, y);
        System.out.println("Inside Derived parameterised constructor");
    }
    void Display(){
        super.Display();
        System.out.println("Inside derived display");
    }

}