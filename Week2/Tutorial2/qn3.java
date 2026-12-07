package Week2.Tutorial2;

class animal {

    String name;
    double weight;
    String color;
    int age;
}

class dog extends animal {

    String breed;
    boolean isIndoor;

    dog(String n, double w, String c, int a, String b, boolean indoor) {
        name = n;
        weight = w;
        color = c;
        age = a;
        breed = b;
        isIndoor = indoor;
    }

    void displayDog() {
        System.out.println("Dog Details:");
        System.out.println("Name: " + name);
        System.out.println("Weight: " + weight);
        System.out.println("Color: " + color);
        System.out.println("Age: " + age);
        System.out.println("Breed: " + breed);
        System.out.println("Is Indoor: " + isIndoor);
    }
}

class cat extends animal {
    double height;
    cat(String n, double w, String c, int a, double h) {
        name = n;
        weight = w;
        color = c;
        age = a;
        height = h;
    }

    void displayCat() {

        System.out.println("\nCat Details:");
        System.out.println("Name: " + name);
        System.out.println("Weight: " + weight);
        System.out.println("Color: " + color);
        System.out.println("Age: " + age);
        System.out.println("Height: " + height);
    }
}

public class qn3 {

    public static void main(String[] args) {
        dog d = new dog("Raja", 64.5, "Brown", 3,
                        "Bull dog", true);

        cat c = new cat("Anup", 55, "White", 2, 2.5);
        d.displayDog();
        c.displayCat();
    }
}
