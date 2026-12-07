package Week2.Workshop2;
interface Swimable {
    void swim();
}
interface Flyable1 {
    void fly();
}
class Duck implements Swimable, Flyable1 {
    @Override
    public void swim() {
        System.out.println("Duck is swimming.");
    }
    @Override
    public void fly() {
        System.out.println("Duck is flying.");
    }
}

public class qn10 {

    public static void main(String[] args) {
        Duck d = new Duck();
        d.swim();
        d.fly();
    }
}