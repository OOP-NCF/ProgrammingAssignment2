package p2_soccer;
public class Midfielder extends Player implements Captainable {

    private double passAccuracy; // percentage, e.g. 87.5

    public Midfielder(String name, int jerseyNumber,
                      int stamina, double passAccuracy) {
        super(name, jerseyNumber, stamina);
        this.passAccuracy = passAccuracy;
    }

    @Override
    public void play() {
        System.out.println(getName() + " controls the tempo, spraying passes "
                + "across the pitch with " + passAccuracy + "% accuracy.");
    }

    @Override
    public void leadTeam() {
        System.out.println(getName() + ": \"Come on lads, stay compact and work hard!\"");
    }

    // Includes pass accuracy on top of the inherited fields
    @Override
    public String toString() {
        return super.toString() + " | Pass accuracy: " + passAccuracy + "%";
    }
}
