import java.util.Scanner;

public class FahrenheitToCelsius {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter Fahrenheit: ");
        double fahrenheit = input.nextDouble();

        double celsius = (fahrenheit - 32) * 5 / 9;

        System.out.println("Celsius = " + celsius);

        input.close();
    }
}

/*
 * Must Know:
 * Temperature Conversion Formulas:
 * 
 * 1. Celsius to Fahrenheit:
 * F = (C * 9 / 5) + 32
 * 
 * 2. Fahrenheit to Celsius:
 * C = (F - 32) * 5 / 9
 * 
 * 3. Celsius to Kelvin:
 * K = C + 273.15
 * 
 * 4. Kelvin to Celsius:
 * C = K - 273.15
 */