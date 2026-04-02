package p4_recipes;
public class ColdDish extends Dish {

    private int chillTimeMinutes;

    public ColdDish(String name, int servings, int chillTimeMinutes) {
        super(name, servings);
        this.chillTimeMinutes = chillTimeMinutes;
    }

    @Override
    public void prepare() {
        System.out.println("Preparing \"" + getName()
                + "\" — refrigerate for " + chillTimeMinutes + " minutes.");
    }

    @Override
    public String toString() {
        return super.toString() + " | Chill time: " + chillTimeMinutes + " min";
    }
}
