import java.util.Scanner;

public class Circle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter radius = ");
        int r = input.nextInt();

        double area = Math.PI * r * r;
        System.out.println("Circle area is = " + area);

    }

}

/**
 * Enter radius =
 * 5
 * Circle area is = 78.53981633974483
 */
