package p4_recipes;
import java.util.ArrayList;

public class HotDish extends Dish implements Customisable {

    private int              ovenTempC;
    private ArrayList<String> modifications;

    public HotDish(String name, int servings, int ovenTempC) {
        super(name, servings);
        this.ovenTempC     = ovenTempC;
        this.modifications = new ArrayList<>();
    }

    @Override
    public void prepare() {
        System.out.println("Preparing \"" + getName()
                + "\" — preheat oven to " + ovenTempC + "°C.");
    }

    @Override
    public void addModification(String mod) {
        modifications.add(mod);
        System.out.println("Modification added to \"" + getName() + "\": " + mod);
    }

    @Override
    public ArrayList<String> getModifications() {
        return modifications;
    }
}
