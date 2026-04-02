public class EmergencyVehicle extends EmergencyResource implements Dispatchable {
    private String  vehicleType;
    private int     crewSize;
    private boolean available;

    public EmergencyVehicle(String resourceName, String resourceId, String location,
                            String vehicleType, int crewSize) {
        super(resourceName, resourceId, location);
        this.vehicleType = vehicleType;
        this.crewSize    = crewSize;
        this.available   = true;
    }

    @Override
    public void activate() {
        System.out.println(vehicleType + " " + getResourceName() +
                           " has been dispatched to " + getLocation() + ".");
    }

    public void respondToCall(String address) {
        System.out.println(getResourceName() + " (" + vehicleType + ") responding to: " + address);
    }

    @Override
    public void dispatch(String destination) {
        available = false;
        System.out.println(getResourceName() + " dispatched to: " + destination);
    }

    @Override
    public boolean isAvailable() {
        return available;
    }

    public String  getVehicleType() { return vehicleType; }
    public int     getCrewSize()    { return crewSize;    }
}
