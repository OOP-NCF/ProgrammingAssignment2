package p3_library;
public class Audiobook extends Publication implements Searchable {

    private int runtimeMinutes;

    public Audiobook(String title, String author, int runtimeMinutes) {
        super(title, author);
        this.runtimeMinutes = runtimeMinutes;
    }

    @Override
    public void borrow(String memberName) {
        if (isAvailable()) {
            setAvailable(false);
            System.out.println(memberName + " has borrowed \"" + getTitle() + "\" (audiobook).");
        } else {
            System.out.println("Sorry, \"" + getTitle() + "\" is already on loan.");
        }
    }

    // Streaming never changes physical availability
    public void stream() {
        System.out.println("Streaming \"" + getTitle()
                + "\" — runtime: " + runtimeMinutes + " minutes.");
    }

    @Override
    public boolean containsKeyword(String keyword) {
        return getTitle().toLowerCase().contains(keyword.toLowerCase());
    }
}
