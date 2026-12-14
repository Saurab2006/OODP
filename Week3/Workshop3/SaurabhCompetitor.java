package Week3.Workshop3;

public class SaurabhCompetitor {
    private int competitorID;//
    private Name name;
    private String level;
    private String country;
    public SaurabhCompetitor(int competitorID, Name name, String level, String country) {
        setCompetitorID(competitorID);
        this.name = name;
        setLevel(level);
        this.country = country;
    }
    public int getCompetitorID() {
        return competitorID;
    }
    public void setCompetitorID(int competitorID) {
        if (competitorID >= 0) {
            this.competitorID = competitorID;
        } else {
            System.out.println("Competitor ID cannot be negative.");
        }
    }
    public Name getName() {
        return name;
    }

    public void setName(Name name) {
        this.name = name;
    }
    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        if (level.equals("Beginner") ||
            level.equals("Intermediate") ||
            level.equals("Advanced")) {

            this.level = level;

        } else {
            System.out.println("Invalid Level");
        }
    }
    public String getCountry() {
        return country;
    }
    public void setCountry(String country) {
        this.country = country;
    }
    public double getOverallScore() {
        return 0.0;
    }
    // METHOD OVERLOADING
    // Method 1: Calculate average score
    public double getOverallScore(double score1, double score2, double score3) {
        return (score1 + score2 + score3) / 3;
    }
    // Method 2: Calculate weighted average score
    public double getOverallScore(
            double score1, double score2, double score3,
            double weight1, double weight2, double weight3) {
        return (score1 * weight1 + score2 * weight2 + score3 * weight3)
                / (weight1 + weight2 + weight3);
    }

}
