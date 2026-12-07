package Week2.Workshop2;
class Vehicle4 {
    void start() {
        System.out.println("Bullet is starting.");
    }
}
class Car3 extends Vehicle4 {
    @Override
    void start() {
        super.start();
        System.out.println("Car is starting.");
    }
}

public class qn6 {
    public static void main(String[] args) {
        Car3 c = new Car3();
        c.start();
    }
}
