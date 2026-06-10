// LabEngineer class inherits from Employee
public class LabEngineer extends Employee {

    // Lab name attribute
    private String labName;

    // Constructor
    public LabEngineer(String memberId, String name,
            double salary, String labName) {

        super(memberId, name, salary);
        this.labName = labName;
    }

    // Overridden method
    @Override
    public void performDuty() {
        System.out.println(name + " is maintaining " + labName);
    }
}