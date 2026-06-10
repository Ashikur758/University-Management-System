// Abstract base class for all university members
public abstract class UniversityMember {

    // Common attributes for all members
    protected String memberId;
    protected String name;

    // Constructor to initialize common data
    public UniversityMember(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
    }

    // Method to display basic information
    public void displayBasicInfo() {
        System.out.println("ID   : " + memberId);
        System.out.println("Name : " + name);
    }

    // Abstract method (must be overridden in subclasses)
    public abstract void performDuty();
}