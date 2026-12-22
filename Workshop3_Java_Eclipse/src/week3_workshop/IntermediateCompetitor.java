package week3_workshop;

/* Question 4: Intermediate subclass */
public class IntermediateCompetitor extends XXXCompetitor {
    public IntermediateCompetitor(int id, Name name, String country, double[] scores) {
        super(id, name, "Intermediate", country, scores);
    }

    @Override
    public double getOverallScore() {
        return super.getOverallScore();
    }
}
