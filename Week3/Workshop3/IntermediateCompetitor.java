package Week3.Workshop3;
public class IntermediateCompetitor extends SaurabhCompetitor {
    public IntermediateCompetitor(int competitorID, Name name, String country) {
        super(competitorID, name, "Intermediate", country);
    }
    @Override
    public double getOverallScore() {
        return 69;
    }
}
