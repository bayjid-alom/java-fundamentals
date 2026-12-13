import java.util.Scanner;

public class ArraySorting {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[] numbers = new int[10];
        System.out.println("Enter 10 numbers:");

        for (int i = 0; i < 10; i++) {
            numbers[i] = sc.nextInt();
        }

        for (int i = 0; i < 10; i++) {
            for (int j = i + 1; j < 10; j++) {
                if (numbers[i] > numbers[j]) {
                    int temp = numbers[i];
                    numbers[i] = numbers[j];
                    numbers[j] = temp;
                }

            }
        }

        System.out.println("Numbers in ascending order:");

        for (int i = 0; i < 10; i++) {
            System.out.print(numbers[i] + " ");
        }

    }

}

/**
 * Enter 10 numbers:
 * 6
 * 5
 * 4
 * 44
 * 3
 * 2
 * 1
 * 7
 * 8
 * 9
 * Numbers in ascending order:
 * 1 2 3 4 5 6 7 8 9 44
 */