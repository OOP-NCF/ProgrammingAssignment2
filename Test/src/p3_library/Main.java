package p3_library;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        Book      b1 = new Book("Harry Potter", "JK Rowling");
        Book      b2 = new Book("LOTR", "Tolkien");
        Audiobook ab = new Audiobook("Zybooks", "Java", 420);

        ArrayList<Publication> catalogue = new ArrayList<>();
        catalogue.add(b1);
        catalogue.add(b2);
        catalogue.add(ab);

        System.out.println("=== Borrow everything ===");
        for (Publication pub : catalogue) {
            pub.borrow("member001");
        }

        System.out.println("\n=== Try borrowing an already-borrowed item ===");
        b1.borrow("member002"); // should be denied

        System.out.println("\n=== Return b1 and borrow again ===");
        b1.returnItem();
        b1.borrow("member002"); // should succeed this time

        System.out.println("\n=== Stream the audiobook (does not change availability) ===");
        ab.stream();

        System.out.println("\n=== Keyword search across all Searchable items ===");
        for (Publication pub : catalogue) {
            if (pub instanceof Searchable) {
                Searchable s = (Searchable) pub;
                boolean found = s.containsKeyword("java");
                if (found) {
                    System.out.println("Matched: " + pub.getTitle());
                }
            }
        }

        System.out.println("\n=== Full catalogue ===");
        for (Publication pub : catalogue) {
            System.out.println(pub);
        }
    }
}
