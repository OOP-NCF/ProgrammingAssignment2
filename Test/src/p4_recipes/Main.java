package p4_recipes;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        HotDish  lasagne  = new HotDish("Lasagne",        4, 180);
        HotDish  roast    = new HotDish("Roast Chicken",  6, 200);
        ColdDish tiramisu = new ColdDish("Tiramisu",      8, 240);

        // Add modifications before cooking
        lasagne.addModification("extra cheese");
        lasagne.addModification("no salt");

        ArrayList<Dish> menu = new ArrayList<>();
        menu.add(lasagne);
        menu.add(roast);
        menu.add(tiramisu);

        System.out.println("=== Prepare all dishes ===");
        for (Dish d : menu) {
            d.prepare(); // polymorphism — each dish prints its own preparation
        }

        System.out.println("\n=== Serve all dishes ===");
        for (Dish d : menu) {
            d.serve();
        }

        System.out.println("\n=== Customisable dishes and their modifications ===");
        for (Dish d : menu) {
            if (d instanceof Customisable) {
                Customisable c = (Customisable) d;
                System.out.println(d.getName() + " modifications: "
                        + c.getModifications());
            }
        }

        System.out.println("\n=== Full menu ===");
        for (Dish d : menu) {
            System.out.println(d);
        }
    }
}
