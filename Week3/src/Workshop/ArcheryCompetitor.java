package Workshop;

public class ArcheryCompetitor extends Competitor {
    public ArcheryCompetitor(int competitorID, String name) {
        super(competitorID, name);
    }

    @Override
    public double getOverallScore() {
        return 85.5;
    }

    public void practiceArchery() {
        System.out.println(name + " is practicing archery.");
    }

    @Override
    public String getFullDetails() {
        return super.getFullDetails() + ", Type: Archery";
    }
}
