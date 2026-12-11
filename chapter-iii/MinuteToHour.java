import java.util.Scanner;

public class MinuteToHour {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter minutes = ");
        int minute = sc.nextInt();

        int hour = minute / 60;
        int newMinute = minute - (hour * 60);

        System.out.println(
                minute + " " + "Minute is equal to =" + " " + hour + " hour and " + newMinute + " " + "Minutes");

    }

}

/**
 * Enter minutes =
 * 75
 * 75 Minute is equal to = 1 hour and 15 Minutes
 */
