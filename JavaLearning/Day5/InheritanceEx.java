package Day5;

public class InheritanceEx {
    public static void main(String[] args) {
        int res = 0;
        Demo2 obj = new Demo2();
        res = obj.num3;
        Demo1 obj2 = new Demo1();
        int res2=0;
        res2 = obj2.num1;
        System.out.println(res);
        System.out.println(res2);
    }
} 

class Demo1{
    int num1 = 10;
    int num2 = 15;

    void display(){
        System.out.println("Inside display");
    }

    void fun(){
        System.out.println("Inside Fun");
    }
}

class Demo2{
    int num3 = 30;
    int num4 = 50;

    void display(){
        System.out.println("Inside display2");
    }

    void fun(){
        System.out.println("Inside Fun2");
    }
}