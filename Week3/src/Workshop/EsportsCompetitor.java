package Workshop;

public class EsportsCompetitor extends Competitor {
    private String gamePlayed;

    public EsportsCompetitor(int competitorID, String name, String gamePlayed) {
        super(competitorID, name);
        this.gamePlayed = gamePlayed;
    }

    public String getGamePlayed() {
        return gamePlayed;
    }

    public void playGame() {
        System.out.println(name + " is playing " + gamePlayed);
    }

    @Override
    public String getFullDetails() {
        return super.getFullDetails() + ", Game: " + gamePlayed;
    }
}
