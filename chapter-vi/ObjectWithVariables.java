class VariableStudent {

    // Instance variables
    String name;
    int age;

}

public class ObjectWithVariables {
    public static void main(String[] args) {

        // Creating object
        VariableStudent s1 = new VariableStudent();

        // Assigning values
        s1.name = "Bayjid";
        s1.age = 20;

        // Displaying values
        System.out.println("Name: " + s1.name);
        System.out.println("Age: " + s1.age);

    }
}