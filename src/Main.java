//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    // Polymorphic method
    public static void performAction(Entity entity) {
        System.out.println("Performing action via polymorphism...");
        entity.action();  // Runtime binding — executes subclass's version
    }

    public static void main(String[] args) {
        // Create subclass objects
        Human human = new Human();
        Robot robot = new Robot();

        // Demonstrate method overriding
        System.out.println("=== Method Overriding ===");
        human.action();
        robot.action();

        // Demonstrate method overloading
        System.out.println("\n=== Method Overloading ===");
        human.displayDetails();
        human.displayDetails("Human: intelligent and emotional");
        robot.displayDetails("Robot: efficient and precise");

        // Demonstrate runtime polymorphism
        System.out.println("\n=== Runtime Polymorphism ===");
        performAction(human);
        performAction(robot);
    }
}