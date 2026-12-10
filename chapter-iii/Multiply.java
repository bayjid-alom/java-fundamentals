import java.util.Scanner;

public class Multiply {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int num1, num2, multiply;

        System.out.println("Enter first number = ");
        num1 = input.nextInt();
        System.out.println("Enter second number = ");
        num2 = input.nextInt();

        multiply = num1 * num2;
        System.out.println("Multiply value is = " + multiply);

    }
}

// Run Command : javac Multiply.java && java Multiply
/**
 * Enter first number =
 * 50
 * Enter second number =
 * 4
 * Multiply value is = 200
 */
