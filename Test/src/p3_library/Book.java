package p3_library;
public class Book extends Publication implements Searchable {

    public Book(String title, String author) {
        super(title, author);
    }

    @Override
    public void borrow(String memberName) {
        if (isAvailable()) {
            setAvailable(false);
            System.out.println(memberName + " has borrowed \"" + getTitle() + "\".");
        } else {
            System.out.println("Sorry, \"" + getTitle() + "\" is already on loan.");
        }
    }

    @Override
    public boolean containsKeyword(String keyword) {
        return getTitle().toLowerCase().contains(keyword.toLowerCase());
    }
}
