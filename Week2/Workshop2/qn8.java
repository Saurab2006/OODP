package Week2.Workshop2;
abstract class Appliance {
    void turnOn() {
        System.out.println("Appliance is switch on.");
    }
    abstract void operate();
}
class WashingMachine extends Appliance {
    @Override
    void operate() {
        System.out.println("Washing machine is new.");
    }
}
public class qn8 {

    public static void main(String[] args) {
        WashingMachine w = new WashingMachine();
        w.turnOn();
        w.operate();
    }
}