package Week3.Workshop3;
public class EsportsCompetitor extends Competitor {
    public EsportsCompetitor(int competitorID, String name) {
        super(competitorID, name);
    }
    @Override
    public double getOverallScore() {
        return 90.0;
    }

    public void displayEsportsDetails() {
        System.out.println("This competitor participates in Esports.");
    }
    // Q13: Child-specific method
    public String getGamePlayed() {
        return "Valorant";
    }
}
