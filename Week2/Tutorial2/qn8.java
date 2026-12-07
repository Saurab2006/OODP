package Week2.Tutorial2;
interface Drivable {
    void start();
    void accelerate();
    void brake();
}
class Car1 implements Drivable {
    public void start() {
        System.out.println("Car is starting");
    }
    public void accelerate() {
        System.out.println("Car is accelerating");
    }
    public void brake() {
        System.out.println("Car is braking");
    }
}
class Truck implements Drivable {
    public void start() {
        System.out.println("Truck is starting");
    }

    public void accelerate() {
        System.out.println("Truck is accelerating");
    }
    public void brake() {
        System.out.println("Truck is braking");
    }
}

public class qn8 {
    public static void main(String[] args) {
        Car1 car = new Car1();
        Truck truck = new Truck();
        car.start();
        car.accelerate();
        car.brake();
        System.out.println();
        truck.start();
        truck.accelerate();
        truck.brake();
    }
}