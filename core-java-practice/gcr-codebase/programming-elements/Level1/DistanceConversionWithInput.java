// Class to convert distance from kilometers to miles with user input
import java.util.Scanner;

class DistanceConversionWithInput {

    public static void main(String[] args) {

        // Create a Scanner Object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create a variable km to store the distance in kilometers
        double km;

        // Prompt the user to enter the distance in kilometers
        System.out.print("Enter the distance in kilometers: ");

        // Take user input for kilometers
        km = input.nextDouble();

        // Create a variable conversionFactor and assign the conversion factor
        // 1 mile = 1.6 km (or 1 km = 0.625 miles)
        double conversionFactor = 0.625;

        // Create a variable miles to calculate the distance in miles
        double miles = km * conversionFactor;

        // Display the result
        System.out.println("The total miles is " + miles + " mile for the given " + km + " km");

        // Close the scanner
        input.close();
    }
}
