// Base class
public class Entity {
    // General action method
    public void action() {
        System.out.println("Entity performs a general action.");
    }

    // Overloaded method 1: No parameters
    public void displayDetails() {
        System.out.println("Displaying default entity details.");
    }

    // Overloaded method 2: With parameter
    public void displayDetails(String detail) {
        System.out.println("Displaying entity details: " + detail);
    }
}