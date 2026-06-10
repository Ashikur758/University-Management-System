// AdministrativeOfficer inherits from Employee
public class AdministrativeOfficer extends Employee {

    // Office section attribute
    private String section;

    // Constructor
    public AdministrativeOfficer(String memberId, String name,
            double salary, String section) {

        super(memberId, name, salary);
        this.section = section;
    }

    // Overridden method
    @Override
    public void performDuty() {
        System.out.println(name + " is managing " + section + " section.");
    }
}