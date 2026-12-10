import java.util.Scanner;

public class Rhombus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the diagonal1 = ");
        int d1 = sc.nextInt();
        System.out.println("Enter the diagonal2 = ");
        int d2 = sc.nextInt();

        int area = (2 / 1 * (d1 * d2));
        System.out.println("Area of Rhombus = " + area);

    }

}

// রম্বসের ক্ষেত্রফল = ১/২ * কর্ণদুটির গুণফল

/**
 * Enter the diagonal1 =
 * 5
 * Enter the diagonal2 =
 * 7 
 * Area of Rhombus = 70
 */
