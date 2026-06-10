// AcademicStaff inherits from Employee (multilevel inheritance)
public class AcademicStaff extends Employee {

    // Department attribute
    protected String department;

    // Constructor
    public AcademicStaff(String memberId, String name, double salary, String department) {
        super(memberId, name, salary); // call Employee constructor
        this.department = department;
    }

    // Overriding duty method
    @Override
    public void performDuty() {
        System.out.println(name + " is teaching in " + department + " department.");
    }
}