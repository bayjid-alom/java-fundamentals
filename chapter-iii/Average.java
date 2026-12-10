import java.util.Scanner;

public class Average {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float num1, num2, num3, average;

        System.out.println("Enter first number = ");
        num1 = sc.nextFloat();
        System.out.println("Enter second number = ");
        num2 = sc.nextFloat();
        System.out.println("Enter third number = ");
        num3 = sc.nextFloat();

        average = (num1 + num2 + num3) / 3;
        System.out.println("Average is = " + average);
    }
}

/**
 * Enter first number =
 * 30
 * Enter second number =
 * 45
 * Enter third number =
 * 97
 * Average is = 57.333332
 */
