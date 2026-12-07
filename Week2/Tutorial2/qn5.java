package Week2.Tutorial2;
class Animals {
    String name;
    double weight;
    Animals(String name, double weight) {
        this.name = name;
        this.weight = weight;
    }
    void makeSound() {
        System.out.println("Cat makes a sound");
    }
}

class Cats extends Animals {
    String breed;
    Cats(String name, double weight, String breed) {
        super(name, weight);
        this.breed = breed;
    }
    @Override
    void makeSound() {
        super.makeSound();
        System.out.println("Meow Meow");
    }
    void display() {
        System.out.println("Cat Details:");
        System.out.println("Name: " + name);
        System.out.println("Weight: " + weight);
        System.out.println("Breed: " + breed);
    }
}
public class qn5 {

    public static void main(String[] args) {
        Cats c = new Cats("Rocky", 5.5, "American");
        c.display();
        c.makeSound();
    }
}
