package week3_workshop;

import java.util.ArrayList;

/*
 * Main demonstration for Workshop 3.
 * Run this file to see the demonstrations for Questions 1-13.
 */
public class Workshop3Demo {
    public static void main(String[] args) {

        double[] scores = {80, 90, 85};
        Name studentName = new Name("Saurabh", "Poddar");

        // Questions 1 and 2: encapsulation, getters, setters and validation.
        System.out.println("QUESTION 1 AND 2: ENCAPSULATION AND VALIDATION");
        XXXCompetitor basic = new XXXCompetitor(
            101, studentName, "Beginner", "Nepal", scores);
        System.out.println(basic.getFullDetails());
        basic.setCountry("India");
        basic.setLevel("Intermediate");
        System.out.println("After allowed updates: " + basic.getFullDetails());

        try {
            basic.setLevel("Expert");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid level handled: " + e.getMessage());
        }

        try {
            new XXXCompetitor(-5, studentName, "Beginner", "Nepal", scores);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid ID handled: " + e.getMessage());
        }

        // Question 3: immutable Name.
        System.out.println("\nQUESTION 3: IMMUTABLE NAME");
        System.out.println("Name: " + studentName);
        System.out.println("Name has final fields and no setter methods.");

        // Question 4: inheritance and runtime polymorphism.
        System.out.println("\nQUESTION 4: POLYMORPHISM");
        XXXCompetitor beginner = new BeginnerCompetitor(
            102, new Name("Asha", "Sharma"), "Nepal", scores);
        XXXCompetitor intermediate = new IntermediateCompetitor(
            103, new Name("Rahul", "Thapa"), "Nepal", scores);
        XXXCompetitor advanced = new AdvancedCompetitor(
            104, new Name("Saurabh", "Poddar"), "Nepal", scores);

        System.out.println("Beginner score: " + beginner.getOverallScore());
        System.out.println("Intermediate score: " + intermediate.getOverallScore());
        System.out.println("Advanced score: " + advanced.getOverallScore());

        // Question 5: overloaded average and weighted average.
        System.out.println("\nQUESTION 5: METHOD OVERLOADING");
        double[] weights = {1, 2, 3};
        System.out.println("Average: " + basic.getOverallScore(scores));
        System.out.println("Weighted average: " +
                           basic.getOverallScore(scores, weights));

        // Question 6: final competitorID.
        System.out.println("\nQUESTION 6: FINAL COMPETITOR ID");
        System.out.println("Competitor ID: " + basic.getCompetitorID());
        // basic.competitorID = 999; // Compilation error: private and final.
        // There is deliberately no setCompetitorID() method.

        // Question 7: final method.
        System.out.println("\nQUESTION 7: FINAL METHOD");
        AdvancedRules rules = new AdvancedRules();
        rules.displayRules();
        // Overriding displayRules() in AdvancedRules causes a compilation error.

        // Questions 8 and 11: upcasting and downcasting.
        System.out.println("\nQUESTIONS 8 AND 11: UPCASTING AND DOWNCASTING");
        XXXCompetitor reference = new AdvancedCompetitor(
            105, new Name("Mina", "Rai"), "Nepal", scores);
        System.out.println("Score through parent reference: " +
                           reference.getOverallScore());
        // reference.extraTraining(); // Compile-time error: not in parent class.
        if (reference instanceof AdvancedCompetitor) {
            ((AdvancedCompetitor) reference).extraTraining();
        }

        // Question 9: Competitor and ArcheryCompetitor.
        System.out.println("\nQUESTION 9: ARCHERY UPCASTING");
        ArcheryCompetitor archer = new ArcheryCompetitor(201, "Saurabh");
        Competitor archeryReference = archer;
        System.out.println("Archery score: " +
                           archeryReference.getOverallScore());
        // archeryReference.shootArrow(); // Not available through parent reference.
        ((ArcheryCompetitor) archeryReference).shootArrow();

        // Question 10: ArrayList<Competitor> and getFullDetails().
        System.out.println("\nQUESTION 10: ARRAYLIST OF COMPETITORS");
        ArrayList<Competitor> competitors = new ArrayList<>();
        competitors.add(new ArcheryCompetitor(301, "Aarav"));
        competitors.add(new EsportsCompetitor(302, "Nisha", "Valorant"));
        competitors.add(new ShootingCompetitor(303, "Kabir"));

        for (Competitor competitor : competitors) {
            System.out.println(competitor.getFullDetails());
            System.out.println("Overall score: " +
                               competitor.getOverallScore());
        }

        // Question 12: instanceof for safe downcasting.
        System.out.println("\nQUESTION 12: INSTANCEOF");
        for (Competitor competitor : competitors) {
            if (competitor instanceof ArcheryCompetitor) {
                ((ArcheryCompetitor) competitor).shootArrow();
            } else if (competitor instanceof EsportsCompetitor) {
                EsportsCompetitor esports = (EsportsCompetitor) competitor;
                System.out.println("Game played: " + esports.getGamePlayed());
            } else if (competitor instanceof ShootingCompetitor) {
                ((ShootingCompetitor) competitor).shootingPractice();
            }
        }

        // Question 13: safely downcast EsportsCompetitor and call getGamePlayed().
        System.out.println("\nQUESTION 13: ESPORTS DOWNCASTING");
        Competitor esportsReference =
            new EsportsCompetitor(401, "Saurabh", "Valorant");
        if (esportsReference instanceof EsportsCompetitor) {
            EsportsCompetitor esports =
                (EsportsCompetitor) esportsReference;
            System.out.println("Game played: " + esports.getGamePlayed());
        }
    }
}
