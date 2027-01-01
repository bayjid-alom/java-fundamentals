import java.util.Scanner;

public class Operator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number = ");
        int a = sc.nextInt();
        System.out.println("First number is = " + a);

        System.out.println("Enter second number = ");
        int b = sc.nextInt();
        System.out.println("Second number is = " + b);

        int addition = a + b;
        System.out.println("Addition value is = " + addition);
        int subtraction = a - b;
        System.out.println("Subtract value is = " + subtraction);
        int multiply = a * b;
        System.out.println("Multiply value is = " + multiply);
        int division = a / b;
        System.out.println("Division value is = " + division);
        int modulus = a % b;
        System.out.println("Modulus value is = " + modulus);

    }

}

/**
 * 55
 * First number is = 55
 * Enter second number =
 * 20
 * Second number is = 20
 * Addition value is = 75
 * Subtract value is = 35
 * Multiply value is = 1100
 * Division value is = 2
 * Modulus value is = 15
 */
