package Week3.Workshop3;
public class Main {
    public static void main(String[] args) {
        Name n1 = new Name("Saurabh", "Sharma");
        // TEST 1: RUNTIME POLYMORPHISM
        SaurabhCompetitor c1 =
                new BeginnerCompetitor(101, n1, "Nepal");
        SaurabhCompetitor c2 =
                new IntermediateCompetitor(102, n1, "Nepal");
        SaurabhCompetitor c3 =
                new AdvancedCompetitor(103, n1, "Nepal");
        // System.out.println("Beginner Score: " + c1.getOverallScore());
        // System.out.println("Intermediate Score: " + c2.getOverallScore());
        // System.out.println("Advanced Score: " + c3.getOverallScore());

        // TEST 2: METHOD OVERLOADING
        double average = c3.getOverallScore(80, 90, 100);
        System.out.println("Average Score: " + average);
        double weightedAverage =
                c3.getOverallScore(80, 90, 100, 2, 3, 5);
        System.out.println("Weighted Average Score: "
                + weightedAverage);
        // TEST 3: UPCASTING USING SaurabhCompetitor
        SaurabhCompetitor c4 = new AdvancedCompetitor(104, n1, "Nepal");

        System.out.println("\nUPCASTING TEST 1");
        System.out.println("Overall Score: "
                + c4.getOverallScore());
        // TEST 4: UPCASTING USING Competitor
        Competitor c5 = new ArcheryCompetitor(201, "Saurabh");
        System.out.println("\nUPCASTING TEST 2");
        System.out.println("Overall Score: "
                + c5.getOverallScore());
        System.out.println(c5.getFullDetails());
        // This causes a compilation error because
        // displayArcheryDetails() belongs only to ArcheryCompetitor.
        // c5.displayArcheryDetails();
    }
}
