package Day4;

class OverloadingMethod {
    int addition(int a, int b) {
        return a + b;
    }

    int addition(int a, int b, int c) {
        return a + b + c;
    }

    int addition(int a, int b, int c, int d) {
        return a + b + c + d;
    }

    float addition(float a, float b) {
        return a + b;
    }
}

public class MethOverloading {
    public static void main(String[] args) {
        OverloadingMethod obj = new OverloadingMethod();

        System.out.println("2 ints: " + obj.addition(10, 20));
        System.out.println("3 ints: " + obj.addition(10, 20, 30));
        System.out.println("4 ints: " + obj.addition(10, 20, 30, 40));
        System.out.println("2 floats: " + obj.addition(5.5f, 2.5f)); // 'f' marks float literals
    }
}