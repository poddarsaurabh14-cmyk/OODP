package week3_workshop;

/* Questions 10, 12 and 13 */
public class EsportsCompetitor extends Competitor {
    private final String gamePlayed;

    public EsportsCompetitor(int id, String name) {
        this(id, name, "Valorant");
    }

    public EsportsCompetitor(int id, String name, String gamePlayed) {
        super(id, name);
        this.gamePlayed = gamePlayed;
    }

    @Override
    public double getOverallScore() {
        return 85.0;
    }

    public String getGamePlayed() {
        return gamePlayed;
    }
}
