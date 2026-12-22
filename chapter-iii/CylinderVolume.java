
import java.util.Scanner;

public class CylinderVolume {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double radius, height, volume;

        System.out.print("Enter radius: ");
        radius = sc.nextDouble();

        System.out.print("Enter height: ");
        height = sc.nextDouble();

        volume = 3.1416 * radius * radius * height;

        System.out.println("Volume of Cylinder: " + volume);

        sc.close();
    }
}

/**
 * Enter radius: 5
 * Enter height: 10
 * Volume of Cylinder: 785.4000000000001
 */