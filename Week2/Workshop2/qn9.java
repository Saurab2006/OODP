package Week2.Workshop2;
interface Runnable {
    void run();
}
class Car4 implements Runnable {
    @Override
    public void run() {
        System.out.println("Car is running.");
    }
}
public class qn9 {

    public static void main(String[] args) {
        Car4 c = new Car4();
        c.run();
    }
}