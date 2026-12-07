package Week2.Tutorial2;
abstract class Vehicle {
    abstract void fuelEfficiency();
    abstract void topSpeed();
}
class Car extends Vehicle {
    double fuel;
    double distance;
    int speed;
    Car(double fuel, double distance, int speed) {
        this.fuel = fuel;
        this.distance = distance;
        this.speed = speed;
    }
    @Override
    void fuelEfficiency() {
        double efficiency = distance / fuel;
        System.out.println("Car Fuel Efficiency: " + efficiency + " km/l");
    }
    @Override
    void topSpeed() {
        System.out.println("Car Top Speed: " + speed + " km/h");
    }
}
class Bike extends Vehicle {
    double fuel;
    double distance;
    int speed;
    Bike(double fuel, double distance, int speed) {
        this.fuel = fuel;
        this.distance = distance;
        this.speed = speed;
    }
    @Override
    void fuelEfficiency() {
        double efficiency = distance / fuel;
        System.out.println("Bike Fuel Efficiency: " + efficiency + " km/l");
    }
    @Override
    void topSpeed() {
        System.out.println("Bike Top Speed: " + speed + " km/h");
    }
}
public class qn7 {
    public static void main(String[] args) {
        Car c = new Car(10, 150, 180);
        Bike b = new Bike(5, 200, 120);
        System.out.println("Car Details:");
        c.fuelEfficiency();
        c.topSpeed();
        System.out.println("\nBike Details:");
        b.fuelEfficiency();
        b.topSpeed();
    }
}
