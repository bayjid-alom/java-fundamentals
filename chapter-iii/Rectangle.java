import java.util.Scanner;

public class Rectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int length, width, area;

        System.out.println("Enter the length = ");
        length = sc.nextInt();
        System.out.println("Enter the width = ");
        width = sc.nextInt();

        area = length * width;
        System.out.println("Area of Rectangle = " + area);

    }
}

/**
 * Enter the length =
 * 20
 * Enter the width =
 * 7
 * Area of Rectangle = 140
 */
