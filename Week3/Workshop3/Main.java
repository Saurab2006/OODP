package Week3.Workshop3;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        Name n1 = new Name("Saurabh", "Yadav");
        // TEST 1: RUNTIME POLYMORPHISM
        SaurabhCompetitor c1 =
                new BeginnerCompetitor(101, n1, "Nepal");

        SaurabhCompetitor c2 =
                new IntermediateCompetitor(102, n1, "Nepal");

        SaurabhCompetitor c3 =
                new AdvancedCompetitor(103, n1, "Nepal");

        // Calling the overridden method using parent references
        // Each object executes its own getOverallScore() method

        // System.out.println("Beginner Score: " + c1.getOverallScore());
        // System.out.println("Intermediate Score: " + c2.getOverallScore());
        // System.out.println("Advanced Score: " + c3.getOverallScore());
        
        // TEST 2: METHOD OVERLOADING
        double average = c3.getOverallScore(80, 90, 100);

        System.out.println("Average Score: " + average);
        double weightedAverage = c3.getOverallScore(80, 90, 100, 2, 3, 5);

        System.out.println("Weighted Average Score: " + weightedAverage);
        // TEST 3: UPCASTING

        SaurabhCompetitor c4 = new AdvancedCompetitor(104, n1, "Nepal");
        System.out.println("\nUPCASTING TEST");
        System.out.println("Overall Score: " + c4.getOverallScore());
        
        // TEST 4: ARRAYLIST AND UPCASTING
        ArrayList<Competitor> competitors = new ArrayList<>();
        Competitor a1 = new ArcheryCompetitor(201, "Ram");
        Competitor e1 = new EsportsCompetitor(202, "Shyam");
        Competitor s1 = new ShootingCompetitor(203, "Hari");

        // Adding all competitor objects to the ArrayList
        competitors.add(a1);
        competitors.add(e1);
        competitors.add(s1);
        System.out.println("\nARRAYLIST COMPETITOR DETAILS");
        for (Competitor c : competitors) {
            System.out.println(c.getFullDetails());
        }

    }
}
