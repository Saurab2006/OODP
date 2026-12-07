package Week2.Workshop2;
class Animal2 {
    Animal2() {
        System.out.println("Animal created");
    }
}

class Dog1 extends Animal2 {
    Dog1() {
        super();
        System.out.println("Dog created");
    }
}

public class qn5 {
    public static void main(String[] args) {
        Dog1 d = new Dog1();

    }
}