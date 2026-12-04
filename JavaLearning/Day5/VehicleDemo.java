package Day5;

public class VehicleDemo {
    public static void main(String arg[]){
        Car c = new Car();
        c.showDetails();
        c.carMethod();

        Bike b = new Bike();
        b.showDetails();
        b.bikeMethod();
    }
}

class Vehicle{
    String brand = "Honda";
    int speed = 80;

    void showDetails(){
        System.out.println("Brand: " + brand + " | Speed: " + speed);
    }
}

class Car extends Vehicle{
    void carMethod(){
        System.out.println("Car has 4 wheels");
    }
}

class Bike extends Vehicle{
    void bikeMethod(){
        System.out.println("Bike has 2 wheels");
    }
}