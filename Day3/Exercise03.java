class Rectangle{
    double length;
    double breadth;

    Rectangle(){
        this(1.0,1.0);
    }

    Rectangle(double side){
        this(side,side);
    }

    Rectangle(double length, double breadth){
        this.length=length;
        this.breadth=breadth;
    }

    double calculateArea(){
        return length*breadth;

    }

    double perimeter(){
        return 2*(breadth+length);
    }

}

public class Exercise03{
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(5,6);
        Rectangle r2 = new Rectangle(54,3);

        System.out.println("Area of rectangle: "+r1.calculateArea());
        System.out.println("Perimeter of rectangle: "+r1.perimeter());

        System.out.println("Area of rectangle: "+r2.calculateArea());
        System.out.println("Perimeter of rectangle: "+r2.perimeter());

    }
}

