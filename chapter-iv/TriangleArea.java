import java.util.Scanner;

public class TriangleArea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a, b, c;

        System.out.println("Enter first number = ");
        a = sc.nextInt();
        System.out.println("Enter second number = ");
        b = sc.nextInt();
        System.out.println("Enter third number = ");
        c = sc.nextInt();

        if ((a + b > c) && (b + c > a) && (c + a) > b) {
            float s = a + b + c / 2;
            double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));
            System.out.println("Triangle area is = " + area);
        } else {
            System.out.println("Triangle is not possible!");

        }
    }

}

/**
 * Ouput : 01
 * Enter first number =
 * 3
 * Enter second number =
 * 4
 * Enter third number =
 * 5
 * Triangle area is = 32.863353450309965
 */

/**
 * Ouput : 02
 * Enter first number =
 * 3
 * Enter second number =
 * 2
 * Enter third number =
 * 4
 * Triangle area is = 20.493901531919196
 */

/**
 * Ouput : 03
 * Enter first number =
 * 4
 * Enter second number =
 * 10
 * Enter third number =
 * 5
 * Triangle is not possible!
 */
