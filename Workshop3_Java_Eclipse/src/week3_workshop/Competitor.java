package week3_workshop;

/* Questions 9, 10, 12 and 13: separate superclass hierarchy */
public class Competitor {
    protected int id;
    protected String name;

    public Competitor(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public double getOverallScore() {
        return 50.0;
    }

    public String getFullDetails() {
        return "ID: " + id + ", Name: " + name;
    }
}
