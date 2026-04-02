package p2_soccer;
public class Striker extends Player {

    private int goals;

    public Striker(String name, int jerseyNumber, int stamina) {
        super(name, jerseyNumber, stamina);
        this.goals = 0;
    }

    @Override
    public void play() {
        System.out.println(getName() + " makes a darting run in behind "
                + "the defence and fires at goal!");
    }

    public void scoreGoal() {
        goals++;
        System.out.println(getName() + " scores! Goals this season: " + goals);
    }
}
