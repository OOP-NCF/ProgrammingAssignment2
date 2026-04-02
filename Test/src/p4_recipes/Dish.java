// Abstract parent for all dish types in the recipe manager
package p4_recipes;
public abstract class Dish {

    private String name;
    private int    servings;

    public Dish(String name, int servings) {
        this.name     = name;
        this.servings = servings;
    }

    public abstract void prepare();

    public void serve() {
        System.out.println("Serving \"" + name + "\" — " + servings + " portion(s).");
    }

    public String getName() {
        return name;
    }

    public int getServings() {
        return servings;
    }

    @Override
    public String toString() {
        return "\"" + name + "\" | Servings: " + servings;
    }
}
