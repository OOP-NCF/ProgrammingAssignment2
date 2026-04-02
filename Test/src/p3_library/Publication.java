// Abstract parent for all catalogue items
package p3_library;
public abstract class Publication {

    private String  title;
    private String  author;
    private boolean available;

    public Publication(String title, String author) {
        this.title     = title;
        this.author    = author;
        this.available = true;
    }

    public abstract void borrow(String memberName);

    public void returnItem() {
        available = true;
        System.out.println("\"" + title + "\" has been returned and is now available.");
    }

    public boolean isAvailable() {
        return available;
    }

    public String getTitle() {
        return title;
    }

    // Protected so subclasses can flip availability inside borrow()
    protected void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        String status = available ? "Available" : "On loan";
        return "\"" + title + "\" by " + author + " [" + status + "]";
    }
}
