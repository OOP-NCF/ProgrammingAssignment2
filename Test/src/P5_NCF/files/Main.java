import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        // --- Create objects ---
        Student s1 = new Student(" Bilbo Baggins ", "NCF-1001", "b@ncf.edu", "Environmental Studies");
        Student s2 = new Student("Taehyung Kim",   "NCF-1042", "t@ncf.edu",  "Philosophy");
        Faculty f  = new Faculty("Dr. Dumbledore", "NCF-2011", "d@ncf.edu",    "Humanities", "Mon/Wed 2–4pm");

        // --- Build list ---
        ArrayList<NCFMember> community = new ArrayList<>();
        community.add(s1);
        community.add(s2);
        community.add(f);

        // --- Students register for tutorials ---
        System.out.println("--- Tutorial Registration ---");
        s1.registerForTutorial("Finding the Ring");
        s2.registerForTutorial("Arirang");

        // --- Faculty offers tutorials ---
        System.out.println("\n--- Tutorials Being Offered ---");
        f.offerTutorial("Finding the Ring");
        f.offerTutorial("Arirang");
        f.hostOfficeHours();

        // --- Loop: contact info ---
        System.out.println("\n--- Contact Information ---");
        for (NCFMember m : community) {
            m.contactInfo();
        }

        // --- instanceof: find Schedulable members ---
        System.out.println("\n--- Student Schedules ---");
        for (NCFMember m : community) {
            if (m instanceof Schedulable s) {
                s.printSchedule();
            }
        }

        // --- toString ---
        System.out.println("\n--- Member Directory ---");
        for (NCFMember m : community) {
            System.out.println(m);
        }
    }
}
