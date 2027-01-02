// Swapping Two Numbers Using a Temporary Variable

public class Swapping {
    public static void main(String[] args) {

        // Declaring variables
        int a, b, temp;

        // Assigning values
        a = 20;
        b = 50;

        // Printing values before swapping
        System.out.println("Before Swapping:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        // Swapping values using temp
        temp = a;
        a = b;
        b = temp;

        // Printing values after swapping
        System.out.println("\nAfter Swapping:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

    }
}

/*
 * Before Swapping:
 * a = 20
 * b = 50
 * 
 * After Swapping:
 * a = 50
 * b = 20
 */