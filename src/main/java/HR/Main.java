package HR;

public class Main {
    public static void main(String[] args) {
        // Create Lecturer
        Lecturer lec = new Lecturer("L001", "Dr. Somchai", 30000);
        System.out.println("=== Lecturer Information ===");
        System.out.println("Lecturer ID: " + lec.getId());
        System.out.println("Lecturer Name: " + lec.getName());
        System.out.println("Current Salary: " + lec.getSalary() + " Baht");
        System.out.println("OT for 5 hours: " + lec.computeOT(5) + " Baht");

        // Test increase salary for Lecturer
        System.out.println("\n-- Test Lecturer Salary Increase --");
        lec.increaseSalary(12, 2); // Should pass condition
        lec.increaseSalary(8, 1);  // Should not pass condition

        System.out.println("\n==========================\n");

        // Create Staff
        Staff staff = new Staff("S001", "Mr. Sompong", 20000);
        System.out.println("=== Staff Information ===");
        System.out.println("Staff ID: " + staff.getId());
        System.out.println("Staff Name: " + staff.getName());
        System.out.println("Current Salary: " + staff.getSalary() + " Baht");
        System.out.println("OT for 5 hours: " + staff.computeOT(5) + " Baht");

        // Test increase salary for Staff
        System.out.println("\n-- Test Staff Salary Increase --");
        staff.increaseSalary(45, 2); // Should pass condition
        staff.increaseSalary(35, 0); // Should not pass condition
    }
}
