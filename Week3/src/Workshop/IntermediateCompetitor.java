package Workshop;

public class IntermediateCompetitor extends nischalcompetitor {

	public IntermediateCompetitor(int competitorID, String name, String level, String Country) {
		super(competitorID, name, level, Country);
	}

	@Override
	public double getOverallScore(int math, int science, int computer) {
		return (math + science + computer) / 3.0 * 1.1;
	}
}
