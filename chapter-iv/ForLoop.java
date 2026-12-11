import java.util.Scanner;

public class ForLoop {
    public static void main(String[] args) {
        int sum, i, n;
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your number = ");
        n = sc.nextInt();

        sum = 0;
        for (i = 0; i <= n; i++) {
            sum = sum + i;
        }
        System.out.println("Summation is = " + sum);

    }

}

/**
 * Enter your number =
 * 10
 * Summation is = 55
 */
