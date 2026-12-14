package Week3.Workshop3;

public class ShootingCompetitor extends Competitor {
    public ShootingCompetitor(int competitorID, String name) {
        super(competitorID, name);
    }

    @Override
    public double getOverallScore() {
        return 95.0;
    }
    public void displayShootingDetails() {
        System.out.println("This competitor participates in Shooting.");
    }
}
