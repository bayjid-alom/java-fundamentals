import java.util.Scanner;

public class EverOrOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number = ");
        int number = sc.nextInt();

        if (number % 2 == 0) {
            System.out.println("Even number.");
        } else {
            System.out.println("Odd number.");
        }

    }

}

/**
 * Enter a number =
 * 15
 * Odd number.
 * 
 * 
 * 
 * Enter a number =
 * 100
 * Even number.
 * 
 * Enter a number =
 * 241118
 * Even number.
 */
