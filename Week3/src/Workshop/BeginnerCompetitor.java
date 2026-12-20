package Workshop;

public class BeginnerCompetitor extends nischalcompetitor {

	public BeginnerCompetitor(int competitorID, String name, String level, String Country) {
		super(competitorID, name, level, Country);
	
	}
	@Override
public double getOverallScore(int math ,int science,int computer) {
	return (math+computer+science)/2.0;
	
}
}
