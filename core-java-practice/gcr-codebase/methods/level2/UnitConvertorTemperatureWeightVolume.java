import java.util.Scanner;

public class UnitConvertorTemperatureWeightVolume {
    public static double convertFahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }

    public static double convertCelsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    public static double convertPoundsToKilograms(double pounds) {
        double pounds2kilograms = 0.453592;
        return pounds * pounds2kilograms;
    }

    public static double convertKilogramsToPounds(double kilograms) {
        double kilograms2pounds = 2.20462;
        return kilograms * kilograms2pounds;
    }

    public static double convertGallonsToLiters(double gallons) {
        double gallons2liters = 3.78541;
        return gallons * gallons2liters;
    }

    public static double convertLitersToGallons(double liters) {
        double liters2gallons = 0.264172;
        return liters * liters2gallons;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter value: ");
        double value = scanner.nextDouble();

        System.out.println("Fahrenheit to Celsius: " + convertFahrenheitToCelsius(value));
        System.out.println("Celsius to Fahrenheit: " + convertCelsiusToFahrenheit(value));
        System.out.println("Pounds to kilograms: " + convertPoundsToKilograms(value));
        System.out.println("Kilograms to pounds: " + convertKilogramsToPounds(value));
        System.out.println("Gallons to liters: " + convertGallonsToLiters(value));
        System.out.println("Liters to gallons: " + convertLitersToGallons(value));

        scanner.close();
    }
}
