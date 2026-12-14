
package Week3.Tutorial3;

class Competitor {

    void display() {
        System.out.println("Competitor participates in a competition.");
    }

}

class Runner extends Competitor {

    void displayRunning() {
        System.out.println("Runner is running.");
    }

}

public class qn6 {

    public static void main(String[] args) {

        Competitor c = new Competitor();

        try {

            Runner r = (Runner) c;

            r.displayRunning();

        } catch (ClassCastException e) {

            System.out.println("Invalid downcasting! Competitor cannot be converted into Runner.");

        }

    }

}
