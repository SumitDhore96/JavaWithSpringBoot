public class Overloading {
        public static void main(String[] args) {
        int sum = 0;
        Overload obj1 = new Overload();
        sum = obj1.addition(10, 20);
        System.out.println("Sum = " + sum);
    }
    
}

class Overload {
    int addition(int a, int b) {
        return a + b;
    }

    int addition(int a, int b, int c) {
        return a + b + c;
    }

    float addition(float a, float b, float c){
        return a + b + c;
    }

    int addition(float a, float b){
        return (int)(a + b);
    }
}

