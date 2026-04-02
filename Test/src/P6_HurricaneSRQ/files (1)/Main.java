import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        // --- Create objects ---
        Shelter          s1 = new Shelter("Riverview High School", "SH-001", "1 Ram Way, Sarasota", 50);
        EmergencyVehicle v1 = new EmergencyVehicle("Unit 7", "EV-101", "North Sarasota Station", "Ambulance", 3);

        // --- Build list ---
        ArrayList<EmergencyResource> resources = new ArrayList<>();
        resources.add(s1);
        resources.add(v1);

        // --- Activate all resources ---
        System.out.println("=== HURRICANE ALERT: ALL RESOURCES ACTIVATING ===");
        for (EmergencyResource r : resources) {
            r.activate();
        }

        // --- Check in residents (second call exceeds capacity) ---
        System.out.println("\n--- Checking In Residents ---");
        s1.checkInResidents(40);
        s1.checkInResidents(20);   // triggers full message

        // --- Vehicle responds to a call ---
        System.out.println("\n--- Vehicle Response ---");
        v1.respondToCall("1234 Osprey Ave, Sarasota");

        // --- instanceof: Reportable ---
        System.out.println("\n--- Shelter Report ---");
        for (EmergencyResource r : resources) {
            if (r instanceof Reportable rep) {
                rep.generateReport();
                System.out.println("  Full? " + rep.isFull());
            }
        }

        // --- instanceof: Dispatchable ---
        System.out.println("\n--- Dispatching Vehicle ---");
        for (EmergencyResource r : resources) {
            if (r instanceof Dispatchable d) {
                d.dispatch("Sarasota Memorial Hospital");
                System.out.println("  " + r.getResourceName() + " available? " + d.isAvailable());
            }
        }

        // --- toString ---
        System.out.println("\n--- Resource Directory ---");
        for (EmergencyResource r : resources) {
            System.out.println(r);
        }
    }
}
