package Week3.Tutorial3;

class Competitor {

    void display() {
        System.out.println("Competitor participates in a competition.");
    }

}

class Shooter extends Competitor {

    void displayGunType() {
        System.out.println("Gun Type: Rifle");
    }

}

public class qn5 {

    public static void main(String[] args) {

        Competitor c = new Shooter();

        if (c instanceof Shooter) {

            Shooter s = (Shooter) c;

            s.displayGunType();

        }

    }

}
