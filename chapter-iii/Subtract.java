import java.util.Scanner;

public class Subtract {
    public static void main(String[] args) {

        Scanner inPUT = new Scanner(System.in);
        float a, b, subtract;

        System.out.println("Enter the first number = ");
        a = inPUT.nextFloat();
        System.out.println("Enter the second number = ");
        b = inPUT.nextFloat();

        subtract = a + b;
        System.out.println("Subtract is = " + subtract);

    }

}

/**
 * Enter the first number =
 * 40.5
 * Enter the second number =
 * 23.4
 * Subtract is = 63.9
 */
