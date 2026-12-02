class Constructor {
    public static void main(String[] args) {
        int sum = 0;
        Arithmetic obj1 = new Arithmetic();
        Arithmetic obj2 = new Arithmetic(10, 20);
        sum = obj1.addition(10, 20);
        sum = obj2.addition(10, 20);
        System.out.println("Sum = " + sum);
    }

}

class Arithmetic {
    Arithmetic() {
        System.out.println("Default Cunstructor");

    }

    Arithmetic(int x, int y) {
        System.out.println("Parameterised Constructor");
    }

    int addition(int a, int b) {
        return a + b;
    }
}
