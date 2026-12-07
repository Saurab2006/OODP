package Week2.Workshop2;
class Vehicle {
    void start() {
        System.out.println("Vehicle name is Jarvis.");
    }
}
class Car extends Vehicle {
    @Override
    void start() {
        System.out.println("Jarvis has started.");
    }
}
public class qn1 {

	public static void main(String[] args) {
		Car c = new Car();
		c.start();

	}

}
