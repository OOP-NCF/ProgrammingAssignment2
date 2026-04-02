public abstract class NCFMember {
    private String name;
    private String ncfId;
    private String email;

    public NCFMember(String name, String ncfId, String email) {
        this.name  = name;
        this.ncfId = ncfId;
        this.email = email;
    }

    public abstract String getRole();

    public void contactInfo() {
        System.out.println(name + " — " + email);
    }

    public String getName()  { return name;  }
    public String getNcfId() { return ncfId; }
    public String getEmail() { return email; }

    @Override
    public String toString() {
        return "Name: " + name + " | ID: " + ncfId + " | Role: " + getRole();
    }
}
