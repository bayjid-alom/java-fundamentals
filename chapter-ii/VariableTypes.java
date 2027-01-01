// Example of Local, Instance and Static Variables

public class VariableTypes {

    // Instance Variable: Declared inside class but outside method.
    String name = "Bayjid";

    // Static Variable: Shared by all objects of the class.
    static String college = "Dhaka Polytechnic";

    // Display Method
    public void display() {

        // Local Variable: Declared inside a method.
        int age = 19;

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("College: " + college);
    }

    // Main Method
    public static void main(String[] args) {

        // Creating an object
        VariableTypes s1 = new VariableTypes();

        // Calling the display method
        s1.display();

    }
}