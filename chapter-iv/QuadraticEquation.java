import java.util.Scanner;

public class QuadraticEquation {
    public static void main(String[] args) {

        int a, b, c;
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter value of A = ");
        a = sc.nextInt();
        System.out.println("Enter value of B = ");
        b = sc.nextInt();
        System.out.println("Enter value of C = ");
        c = sc.nextInt();

        double d = ((b * b) - (4 * a * c));
        if (d > 0) {
            double x1 = (-b + Math.sqrt(d)) / (2 * a);
            double x2 = (-b - Math.sqrt(d)) / (2 * a);
            System.out.println("The root are = " + x1 + " and " + x2);
        } else if (d == 0) {
            double x = (-b / (2 * a));
            System.out.println("The root are = " + x);
        } else {
            System.out.println("The root are not possible.");
        }

    }

}

/**
 * Enter value of A =
 * 1
 * Enter value of B =
 * 5
 * Enter value of C =
 * 6
 * The root are = -2.0 and -3.0
 */
