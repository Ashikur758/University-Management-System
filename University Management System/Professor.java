// Professor class inherits from AcademicStaff
public class Professor extends AcademicStaff {

    // Professor-specific attributes
    private String researchArea;
    private int publications;
    private double researchGrant;

    // Constructor
    public Professor(String memberId, String name, double salary,
            String department, String researchArea,
            int publications, double researchGrant) {

        super(memberId, name, salary, department); // call parent constructor
        this.researchArea = researchArea;
        this.publications = publications;
        this.researchGrant = researchGrant;
    }

    // Overridden method (Dynamic Binding example)
    @Override
    public void performDuty() {
        System.out.println(name + " is researching on " + researchArea);
    }

    // Professor-specific method (used in downcasting)
    public void showResearchProfile() {
        System.out.println("Research Area   : " + researchArea);
        System.out.println("Publications    : " + publications);
        System.out.println("Research Grant  : " + researchGrant);
    }
}