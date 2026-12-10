import java.util.Scanner;

public class Add {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter the first number =");
        int a = input.nextInt();
        System.out.println("Enter the second number =");
        int b = input.nextInt();

        int sum = a + b;
        System.out.println("Addition value is = " + sum);
    }
}


/**
 * Enter the first number =
 * 20
 * Enter the second number =
 * 24
 * Addition value is = 44
 */
