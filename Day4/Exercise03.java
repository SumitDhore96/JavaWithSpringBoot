class Parent{
    Parent(int a, int b) {
        System.out.println("This is the parent class constructor. And sum = "+(a+b));
    }
    void display(){
        System.out.println("This is the parent class method");
}
}

class Child extends Parent{
    Child(int a, int b) {
        super(a, b);
    }
    void display(){
        System.out.println("This is the child class method");
        super.display();
    }
    
}

public class Exercise03 {
    public static void main(String[] args) {
        Child c = new Child(10, 20);
        c.display();
        // c.super.display();
    }
}
