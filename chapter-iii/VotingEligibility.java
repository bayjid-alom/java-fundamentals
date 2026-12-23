import java.util.Scanner;

public class VotingEligibility {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        if (age >= 18) {
            if (age >= 18) {
                System.out.println("You can vote.");
            } else {
                System.out.println("You cannot vote.");
            }
        } else {
            System.out.println("You are too young.");
        }
    }
}