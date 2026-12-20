
package Workshop;

public class nischalcompetitor {

    private int competitor;
    private String name;
    private String level;
    private String country;

    public nischalcompetitor(int competitorID, String name, String level,
                             String country) {

        this.competitor = competitorID;
        this.name = name;
        setLevel(level);
        this.country = country;
    }

    public int getCompetitor() {
        return competitor;
    }

    public int getCompetitorID() {
        return competitor;
    }

    public void setCompetitor(int competitor) {
        if (competitor >= 0) {
            this.competitor = competitor;
        } else {
            System.out.println("Competitor ID cannot be negative!");
        }
    }

    public void setCompetitorID(int competitorID) {
        setCompetitor(competitorID);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
	        if (level != null &&
	                (level.equals("Beginner")
	                        || level.equals("Intermediate")
	                        || level.equals("Advanced"))) {
            this.level = level;
        } else {
	            System.out.println("Invalid Level!");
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

	    public double getOverallScore(int math, int science, int computer) {
	        return 0.0;
	    }
}
