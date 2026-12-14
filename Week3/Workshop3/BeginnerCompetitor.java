package Week3.Workshop3;
public class BeginnerCompetitor extends SaurabhCompetitor {
    public BeginnerCompetitor(int competitorID, Name name, String country) {
        super(competitorID, name, "Beginner", country);
    }
    @Override
    public double getOverallScore() {
        return 40.0;
    }
}
