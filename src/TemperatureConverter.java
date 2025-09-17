
import java.util.Scanner;

public class TemperatureConverter {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("\nWelcome to Temperature Converter");

        System.out.print("\nChoose your temperature scale.\nPress 'C' for Celsius or 'F' for Fahrenheit: ");
        String temperatureScale = input.next();

        if (temperatureScale.equalsIgnoreCase("c"))
        {
            System.out.print("\nEnter the temperature in Celsius: ");
            float tempInCelsius = input.nextFloat();
            float tempConvertedToFahrenheit = celsiusToFahrenheit(tempInCelsius);
            System.out.printf("%.2f C in Fahrenheit scale is %.2f ", tempInCelsius, tempConvertedToFahrenheit);
        }

        else if (temperatureScale.equalsIgnoreCase("f"))
        {
            System.out.print("\nEnter the temperature in Fahrenheit: ");
            float tempInFahrenheit = input.nextFloat();
            float tempConvertedToCelsius = fahrenheitToCelsius(tempInFahrenheit);
            System.out.printf( "%.2f F in Celsius scale is %.2f " , tempInFahrenheit , tempConvertedToCelsius );
        }

        else {
            System.out.println("\nWrong Input!");
        }
    }

    //Method that converts Fahrenheit to Celsius scale.
    public static float fahrenheitToCelsius(float tempInFahrenheit){
        return ((tempInFahrenheit-32)*5)/9;
    }

    //Method that converts Celsius to Fahrenheit scale.
    public static float celsiusToFahrenheit(float tempInCelsius){
        return (tempInCelsius * 9) / 5 + 32;
    }

}