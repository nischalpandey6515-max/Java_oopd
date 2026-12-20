package Workshop;

public class ShootingCompetitor extends Competitor {
    public ShootingCompetitor(int competitorID, String name) {
        super(competitorID, name);
    }

    public void practiceShooting() {
        System.out.println(name + " is practicing shooting.");
    }

    @Override
    public String getFullDetails() {
        return super.getFullDetails() + ", Type: Shooting";
    }
}
