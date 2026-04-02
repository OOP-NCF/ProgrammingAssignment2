public class Faculty extends NCFMember {
    private String department;
    private String officeHours;

    public Faculty(String name, String ncfId, String email, String department, String officeHours) {
        super(name, ncfId, email);
        this.department  = department;
        this.officeHours = officeHours;
    }

    @Override
    public String getRole() {
        return "Faculty";
    }

    public void offerTutorial(String tutorialName) {
        System.out.println(getName() + " is offering: " + tutorialName);
    }

    public void hostOfficeHours() {
        System.out.println(getName() + " holds office hours: " + officeHours);
    }

    public String getDepartment()  { return department;  }
    public String getOfficeHours() { return officeHours; }
}
