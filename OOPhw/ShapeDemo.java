class Shape {
    double calculateArea() {
        return 0;
    }
}

class Circle extends Shape {
    double r;

    Circle(double r) {
        this.r = r;
    }

    @Override
    double calculateArea() {
        return Math.PI * r * r;
    }
}

class Rectangle extends Shape {
    double l, w;

    Rectangle(double l, double w) {
        this.l = l;
        this.w = w;
    }

    @Override
    double calculateArea() {
        return l * w;
    }
}

class Triangle extends Shape {
    double b, h;

    Triangle(double b, double h) {
        this.b = b;
        this.h = h;
    }

    @Override
    double calculateArea() {
        return 0.5 * b * h;
    }
}

public class ShapeDemo {
    public static void main(String[] args) {
        Shape s = new Circle(5);
        System.out.println(s.calculateArea());
        s = new Rectangle(10, 5);
        System.out.println(s.calculateArea());
        s = new Triangle(8, 6);
        System.out.println(s.calculateArea());
    }
}