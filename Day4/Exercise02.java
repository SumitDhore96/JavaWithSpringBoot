class Vehicle {
    String brand;
    float speed;

    Vehicle(String brand, float speed) {
        this.brand = brand;
        this.speed = speed;
    }

    void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed + " km/h");
    }
}

class Car extends Vehicle {
    int numDoors;

    Car(String brand, float speed, int numDoors) {
        super(brand, speed);
        this.numDoors = numDoors;
    }

    void displayCarInfo() {
        displayInfo();
        System.out.println("Number of Doors: " + numDoors);
    }
}

class Bike extends Vehicle {
    boolean hasCarrier;

    Bike(String brand, float speed, boolean hasCarrier) {
        super(brand, speed);
        this.hasCarrier = hasCarrier;
    }

    void displayBikeInfo() {
        displayInfo();
        System.out.println("Has Carrier: " + hasCarrier);
    }
}
public class Exercise02 {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 180.0f, 4);
        Bike bike = new Bike("Honda", 120.0f, true);

        System.out.println("Car Information:");
        car.displayCarInfo();

        System.out.println("\nBike Information:");
        bike.displayBikeInfo();
    }
    
}
