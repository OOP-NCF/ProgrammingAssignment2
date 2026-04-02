// Abstract parent for all player positions
package p2_soccer;
public abstract class Player {

    private String name;
    private int    jerseyNumber;
    private int    stamina;

    public Player(String name, int jerseyNumber, int stamina) {
        this.name         = name;
        this.jerseyNumber = jerseyNumber;
        this.stamina      = stamina;
    }

    // Each position describes what it does during a match
    public abstract void play();

    public void train(int amount) {
        stamina = Math.min(100, stamina + amount);
        System.out.println(name + " trained. Stamina now: " + stamina);
    }

    public String getName() {
        return name;
    }

    public int getStamina() {
        return stamina;
    }

    @Override
    public String toString() {
        return name + " | #" + jerseyNumber + " | Stamina: " + stamina;
    }
}
