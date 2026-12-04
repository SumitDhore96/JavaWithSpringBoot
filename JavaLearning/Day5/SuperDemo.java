package Day5;

public class SuperDemo {
    public static void main(String arg[]){
        Child obj = new Child(10, 20);
        obj.display();
    }
}

class Parent{
    int x;

    Parent(int x){
        this.x = x;
        System.out.println("Parent parameterized constructor: " + x);
    }

    void display(){
        System.out.println("Parent display: x = " + x);
    }
}

class Child extends Parent{
    int y;

    Child(int x, int y){
        super(x);
        this.y = y;
        System.out.println("Child parameterized constructor: " + y);
    }

    void display(){
        super.display();
        System.out.println("Child display: y = " + y);
    }
}