package p2_soccer;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        Goalkeeper gk  = new Goalkeeper("Jose Araya",  1, 78);
        Midfielder mid = new Midfielder("Manuel R ",  8, 91, 87.5);
        Striker    str = new Striker   ("Bruno V", 9, 85);

        ArrayList<Player> squad = new ArrayList<>();
        squad.add(gk);
        squad.add(mid);
        squad.add(str);

        System.out.println("=== Match day — each player in action ===");
        for (Player p : squad) {
            p.play(); // polymorphism: each class runs its own version
        }

        System.out.println("\n=== Training session ===");
        for (Player p : squad) {
            p.train(10);
        }

        System.out.println("\n=== Captain's team talk ===");
        for (Player p : squad) {
            if (p instanceof Captainable) {
                Captainable captain = (Captainable) p;
                captain.leadTeam();
            }
        }

        System.out.println("\n=== Striker scores twice ===");
        for (Player p : squad) {
            if (p instanceof Striker) {
                Striker s = (Striker) p;
                s.scoreGoal();
                s.scoreGoal();
            }
        }

        System.out.println("\n=== Final squad status ===");
        for (Player p : squad) {
            System.out.println(p);
        }
    }
}
