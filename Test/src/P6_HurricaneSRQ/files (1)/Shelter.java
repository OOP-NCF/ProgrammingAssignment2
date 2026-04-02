public class Shelter extends EmergencyResource implements Reportable {
    private int capacity;
    private int currentOccupancy;

    public Shelter(String resourceName, String resourceId, String location, int capacity) {
        super(resourceName, resourceId, location);
        this.capacity         = capacity;
        this.currentOccupancy = 0;
    }

    @Override
    public void activate() {
        System.out.println(getResourceName() + " at " + getLocation() + " is now open and accepting residents.");
    }

    public void checkInResidents(int count) {
        if (currentOccupancy + count > capacity) {
            System.out.println(getResourceName() + " is full — cannot check in " + count +
                               " more residents. Capacity: " + capacity +
                               " | Current: " + currentOccupancy);
        } else {
            currentOccupancy += count;
            System.out.println(count + " residents checked in to " + getResourceName() +
                               ". Occupancy: " + currentOccupancy + "/" + capacity);
        }
    }

    @Override
    public void generateReport() {
        System.out.println("--- Shelter Report: " + getResourceName() + " ---");
        System.out.println("  Location   : " + getLocation());
        System.out.println("  Capacity   : " + capacity);
        System.out.println("  Occupancy  : " + currentOccupancy);
        System.out.println("  Status     : " + (isFull() ? "FULL" : "Space available"));
    }

    @Override
    public boolean isFull() {
        return currentOccupancy >= capacity;
    }

    public int getCapacity()         { return capacity;         }
    public int getCurrentOccupancy() { return currentOccupancy; }
}
