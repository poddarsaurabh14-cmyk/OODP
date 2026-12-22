package week3_workshop;

/* Questions 1, 2, 4, 5, 6, 8 and 11 */
public class XXXCompetitor {
    private final int competitorID; // Question 6: final, assigned only in constructor
    private Name name;
    private String level;
    private String country;
    private double[] scores;

    public XXXCompetitor(int competitorID, Name name, String level,
                         String country, double[] scores) {
        if (competitorID < 0) {
            throw new IllegalArgumentException("Competitor ID cannot be negative.");
        }
        this.competitorID = competitorID;
        this.name = name;
        setLevel(level);
        this.country = country;
        setScores(scores);
    }

    public int getCompetitorID() { return competitorID; }
    public Name getName() { return name; }
    public String getLevel() { return level; }
    public String getCountry() { return country; }
    public double[] getScores() { return scores.clone(); }

    // Setters for fields that are allowed to change.
    public void setName(Name name) { this.name = name; }

    public void setLevel(String level) {
        if (!"Beginner".equals(level) &&
            !"Intermediate".equals(level) &&
            !"Advanced".equals(level)) {
            throw new IllegalArgumentException(
                "Level must be Beginner, Intermediate, or Advanced.");
        }
        this.level = level;
    }

    public void setCountry(String country) { this.country = country; }

    public void setScores(double[] scores) {
        if (scores == null || scores.length == 0) {
            throw new IllegalArgumentException("At least one score is required.");
        }
        this.scores = scores.clone();
    }

    // Question 4: overridden in each subclass.
    public double getOverallScore() {
        return getOverallScore(scores);
    }

    // Question 5: overloaded method - simple average.
    public double getOverallScore(double[] values) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("Scores cannot be empty.");
        }
        double total = 0;
        for (double value : values) total += value;
        return total / values.length;
    }

    // Question 5: overloaded method - weighted average.
    public double getOverallScore(double[] values, double[] weights) {
        if (values == null || weights == null ||
            values.length == 0 || values.length != weights.length) {
            throw new IllegalArgumentException("Invalid scores or weights.");
        }

        double weightedTotal = 0;
        double totalWeight = 0;
        for (int i = 0; i < values.length; i++) {
            if (weights[i] < 0) {
                throw new IllegalArgumentException("Weights cannot be negative.");
            }
            weightedTotal += values[i] * weights[i];
            totalWeight += weights[i];
        }

        if (totalWeight == 0) {
            throw new IllegalArgumentException("Total weight cannot be zero.");
        }
        return weightedTotal / totalWeight;
    }

    public String getFullDetails() {
        return "ID: " + competitorID + ", Name: " + name +
               ", Level: " + level + ", Country: " + country;
    }
}
