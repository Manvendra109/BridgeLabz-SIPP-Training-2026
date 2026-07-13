// Class to convert distance from feet to yards and miles
import java.util.Scanner;

class DistanceConversionFeetToYardsMiles {

    public static void main(String[] args) {

        // Create a Scanner Object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create a variable distanceInFeet to store the distance in feet
        double distanceInFeet;

        // Prompt the user to enter the distance in feet
        System.out.print("Enter the distance in feet: ");

        // Take user input for distance in feet
        distanceInFeet = input.nextDouble();

        // Create a variable feetPerYard to store the conversion factor
        // 1 yard = 3 feet
        double feetPerYard = 3;

        // Create a variable distanceInYards to calculate distance in yards
        double distanceInYards = distanceInFeet / feetPerYard;

        // Create a variable yardsPerMile to store the conversion factor
        // 1 mile = 1760 yards
        int yardsPerMile = 1760;

        // Create a variable distanceInMiles to calculate distance in miles
        double distanceInMiles = distanceInYards / yardsPerMile;

        // Display the result
        System.out.println("The distance in yards is " + distanceInYards + " while the distance in miles is " + distanceInMiles);

        // Close the scanner
        input.close();
    }
}
