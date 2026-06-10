// Employee class inherits from UniversityMember
public class Employee extends UniversityMember {

    // Employee specific attribute
    protected double salary;

    // Constructor
    public Employee(String memberId, String name, double salary) {
        super(memberId, name); // call parent constructor
        this.salary = salary;
    }

    // Overridden method (can be overridden further)
    @Override
    public void performDuty() {
        System.out.println(name + " is performing general employee duties.");
    }
}