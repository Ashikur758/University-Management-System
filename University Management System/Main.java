import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // ArrayList to store all university members (polymorphism)
        ArrayList<UniversityMember> members = new ArrayList<>();

        // Adding Professor object
        members.add(new Professor(
                "PRF-001",
                "Dr. Ziaur Rahman",
                120000,
                "ICT",
                "Blockchain & Cybersecurity",
                40,
                5000000));

        // Adding Administrative Officer
        members.add(new AdministrativeOfficer(
                "ADM-001",
                "Mr. Md. Nasir Uddin",
                50000,
                "Assistant Registrar"));

        // Adding Lab Engineer
        members.add(new LabEngineer(
                "LAB-001",
                "Md. Ismail Hossin",
                60000,
                "EEE Lab"));

        // -------------------------------
        // Display basic info
        // -------------------------------
        System.out.println("=== BASIC INFORMATION ===");
        for (UniversityMember m : members) {
            m.displayBasicInfo();
            System.out.println();
        }

        // -------------------------------
        // Dynamic Binding (Runtime Polymorphism)
        // -------------------------------
        System.out.println("=== DUTY (DYNAMIC BINDING) ===");
        for (UniversityMember m : members) {
            m.performDuty();
        }

        // -------------------------------
        // Downcasting example
        // -------------------------------
        System.out.println("=== PROFESSOR DETAILS (DOWNCASTING) ===");
        for (UniversityMember m : members) {

            if (m instanceof Professor) { // safe check
                Professor p = (Professor) m; // downcast
                p.showResearchProfile(); // subclass method call
            }
        }
    }
}