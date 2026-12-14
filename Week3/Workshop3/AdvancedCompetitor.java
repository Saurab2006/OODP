package Week3.Workshop3;

public class AdvancedCompetitor extends SaurabhCompetitor {
    public AdvancedCompetitor(int competitorID, Name name, String country) {
        super(competitorID, name, "Advanced", country);
    }
    @Override
    public double getOverallScore() {
        return 96.35;
    }
    public void extraTraining() {
        System.out.println("Advanced competitor is doing extra training.");
    }
}
