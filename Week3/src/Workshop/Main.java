
package Workshop;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        nischalcompetitor c = new nischalcompetitor(
                101, "Nischal Pandey", "Intermediate", "Nepal");

        c.setName("Nischal Pandey");
        c.setLevel("Advanced");
        c.setCountry("Nepal");

        System.out.println("Updated Details:");
        System.out.println("ID: " + c.getCompetitorID());
        System.out.println("Name: " + c.getName());
        System.out.println("Level: " + c.getLevel());
        System.out.println("Country: " + c.getCountry());

        Name name = new Name("Nischal", "Pandey");
        System.out.println("Full Name: " + name.getFullName());

        BeginnerCompetitor beginner =
                new BeginnerCompetitor(102, "Nischal", "Beginner", "Nepal");
        IntermediateCompetitor intermediate =
                new IntermediateCompetitor(103, "Nischal", "Intermediate", "Nepal");
        AdvancedCompetitor advanced =
                new AdvancedCompetitor(104, "Nischal", "Advanced", "Nepal");

        System.out.println("Beginner Score: " + beginner.getOverallScore(80, 90, 85));
        System.out.println("Intermediate Score: " + intermediate.getOverallScore(80, 90, 85));
        System.out.println("Advanced Score: " + advanced.getOverallScore(80, 90, 85));
        advanced.extraTraining();

        ArrayList<Competitor> competitors = new ArrayList<>();
        competitors.add(new ArcheryCompetitor(201, "Nischal"));
        competitors.add(new EsportsCompetitor(202, "Nischal", "Valorant"));
        competitors.add(new ShootingCompetitor(203, "Nischal"));

        for (Competitor competitor : competitors) {
            System.out.println(competitor.getFullDetails());

            if (competitor instanceof ArcheryCompetitor) {
                ((ArcheryCompetitor) competitor).practiceArchery();
            }
            if (competitor instanceof EsportsCompetitor) {
                ((EsportsCompetitor) competitor).playGame();
            }
            if (competitor instanceof ShootingCompetitor) {
                ((ShootingCompetitor) competitor).practiceShooting();
            }
        }

        new CompetitionRules().displayRules();
        new AdvancedRules().displayRules();
    }
}
