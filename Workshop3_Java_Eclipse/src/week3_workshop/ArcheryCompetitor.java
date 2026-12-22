package week3_workshop;

/* Questions 9, 10 and 12 */
public class ArcheryCompetitor extends Competitor {
    public ArcheryCompetitor(int id, String name) {
        super(id, name);
    }

    @Override
    public double getOverallScore() {
        return 90.0;
    }

    public void shootArrow() {
        System.out.println(name + " is practising archery.");
    }
}
