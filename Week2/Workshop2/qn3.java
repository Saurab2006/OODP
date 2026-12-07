package Week2.Workshop2;
class Animal {
	void sound() {
		System.out.println("Lion is a dangerous animal");
	}
}
class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Bhau Bhau");
    }
}
class Cat extends Animal {
    @Override
    void sound() {
        System.out.println("Meow");
    }
}
public class qn3 {

	public static void main(String[] args) {
		   Dog d = new Dog();
	        Cat c = new Cat();
	        d.sound();
	        c.sound();

	}

}
