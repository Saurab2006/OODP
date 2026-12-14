package Week3.Tutorial3;
final class Vehicle {
    void start() {
        System.out.println("Vehicle is starting.");
    }

}
class Car extends Vehicle {
}
public class qn4 {

    public static void main(String[] args) {

        Vehicle v = new Vehicle();
        v.start();

    }

}
