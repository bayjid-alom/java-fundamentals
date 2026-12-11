import java.util.Scanner;

public class CelciusToFahrenheit {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        float celcius, fahrenheit;

        System.out.println("Enter the temperature in Celcius = ");
        celcius = sc.nextFloat();

        fahrenheit = ((9 * celcius) / 5) + 32;
        System.out.println("Temperature in Fahrenheit = " + fahrenheit);

    }

}

/**
 * Enter the temperature in Celcius =
 * 35
 * Temperature in Fahrenheit = 95.0
 */
