package Day4;

public class ThisKeyword {
    public static void main(String[] args) {
        Demo obj = new Demo(10, 20);
        obj.display();
    }
}

class Demo {
    int c = 30;
    int d = 40;

    Demo(int c, int d) {
        this.c = c; 
        this.d = d;
    }

    void display() {
        System.out.println("Value of c is: " + c);
        System.out.println("Value of d is: " + d);
    }
}