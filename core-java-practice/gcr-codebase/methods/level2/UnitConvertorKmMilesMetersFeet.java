import java.util.Scanner;

public class UnitConvertorKmMilesMetersFeet {
    public static double convertKmToMiles(double km) {
        double km2miles = 0.621371;
        return km * km2miles;
    }

    public static double convertMilesToKm(double miles) {
        double miles2km = 1.60934;
        return miles * miles2km;
    }

    public static double convertMetersToFeet(double meters) {
        double meters2feet = 3.28084;
        return meters * meters2feet;
    }

    public static double convertFeetToMeters(double feet) {
        double feet2meters = 0.3048;
        return feet * feet2meters;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter value: ");
        double value = scanner.nextDouble();

        System.out.println("Kilometers to miles: " + convertKmToMiles(value));
        System.out.println("Miles to kilometers: " + convertMilesToKm(value));
        System.out.println("Meters to feet: " + convertMetersToFeet(value));
        System.out.println("Feet to meters: " + convertFeetToMeters(value));

        scanner.close();
    }
}
