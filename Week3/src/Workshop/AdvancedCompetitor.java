package Workshop;

public class AdvancedCompetitor extends nischalcompetitor {

    public AdvancedCompetitor(int competitorID, String name, String level, String country) {
        super(competitorID, name, level, country);
    }

    @Override
    public double getOverallScore(int math, int science, int computer) {
        return (math + science + computer) / 3.0 * 1.2;
    }

    public void extraTraining() {
        System.out.println("Advanced competitor is receiving extra training.");
    }
}
