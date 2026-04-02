import java.util.ArrayList;

public class Student extends NCFMember implements Schedulable {
    private String            major;
    private ArrayList<String> registeredTutorials;

    public Student(String name, String ncfId, String email, String major) {
        super(name, ncfId, email);
        this.major               = major;
        this.registeredTutorials = new ArrayList<>();
    }

    @Override
    public String getRole() {
        return "Student";
    }

    public void registerForTutorial(String tutorialName) {
        registeredTutorials.add(tutorialName);
        System.out.println(getName() + " registered for: " + tutorialName);
    }

    @Override
    public void printSchedule() {
        if (registeredTutorials.isEmpty()) {
            System.out.println(getName() + " has no tutorials registered.");
        } else {
            System.out.println(getName() + "'s schedule:");
            for (String t : registeredTutorials) {
                System.out.println("  - " + t);
            }
        }
    }

    public String getMajor() { return major; }
}
