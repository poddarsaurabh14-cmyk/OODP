package week3_workshop;

/* Questions 4, 8 and 11: Advanced subclass */
public class AdvancedCompetitor extends XXXCompetitor {
    public AdvancedCompetitor(int id, Name name, String country, double[] scores) {
        super(id, name, "Advanced", country, scores);
    }

    @Override
    public double getOverallScore() {
        return super.getOverallScore() * 1.10;
    }

    public void extraTraining() {
        System.out.println(getName() + " is attending extra training.");
    }
}
