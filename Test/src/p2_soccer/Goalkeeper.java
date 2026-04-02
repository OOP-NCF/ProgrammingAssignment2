package p2_soccer;
public class Goalkeeper extends Player {

    private int cleanSheets;

    public Goalkeeper(String name, int jerseyNumber, int stamina) {
        super(name, jerseyNumber, stamina);
        this.cleanSheets = 0;
    }

    @Override
    public void play() {
        System.out.println(getName() + " dives to his right and tips the ball over the bar!");
    }

    public void recordCleanSheet() {
        cleanSheets++;
        System.out.println(getName() + " keeps a clean sheet! Total: " + cleanSheets);
    }
}
