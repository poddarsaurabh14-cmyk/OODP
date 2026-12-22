package week3_workshop;

/* Questions 10 and 12 */
public class ShootingCompetitor extends Competitor {
    public ShootingCompetitor(int id, String name) {
        super(id, name);
    }

    @Override
    public double getOverallScore() {
        return 95.0;
    }

    public void shootingPractice() {
        System.out.println(name + " is practising target shooting.");
    }
}
