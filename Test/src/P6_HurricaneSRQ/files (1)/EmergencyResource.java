public abstract class EmergencyResource {
    private String resourceName;
    private String resourceId;
    private String location;

    public EmergencyResource(String resourceName, String resourceId, String location) {
        this.resourceName = resourceName;
        this.resourceId   = resourceId;
        this.location     = location;
    }

    public abstract void activate();

    public void reportStatus() {
        System.out.println(resourceName + " [" + resourceId + "] — Location: " + location);
    }

    public String getResourceName() { return resourceName; }
    public String getResourceId()   { return resourceId;   }
    public String getLocation()     { return location;     }

    @Override
    public String toString() {
        return "Resource: " + resourceName + " | ID: " + resourceId + " | Location: " + location;
    }
}
