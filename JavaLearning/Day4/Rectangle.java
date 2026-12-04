package Day4;

public class Rectangle {
    public static void main(String[] args) {
        BoxRectangle r1 = new BoxRectangle(10,5);
        BoxRectangle r2 = new BoxRectangle(16,7);

        System.out.println("Rectangle 1 has Area: " + r1.calculateArea() + ", Perimeter: " + r1.calculatePerimeter());
        System.out.println("Rectangle 2 has Area: " + r2.calculateArea() + ", Perimeter: " + r2.calculatePerimeter());
    }
}

class BoxRectangle{
    double length;
    double breadth;

    BoxRectangle(double length, double breadth){
        this.length= length;
        this.breadth= breadth;

    }
    double calculateArea(){
        return length*breadth;
    }

    double calculatePerimeter(){
        return 2 *(length+breadth);
    }
}
