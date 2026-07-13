// Class to convert height from centimeters to feet and inches
import java.util.Scanner;

class HeightConversion {

    public static void main(String[] args) {

        // Create a Scanner Object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create a variable heightInCm to store the height in centimeters
        double heightInCm;

        // Prompt the user to enter the height in centimeters
        System.out.print("Enter your height in centimeters: ");

        // Take user input for height in centimeters
        heightInCm = input.nextDouble();

        // Create a variable cmPerInch and assign the conversion factor
        // 1 inch = 2.54 cm
        double cmPerInch = 2.54;

        // Create a variable inchesPerFoot and assign the conversion factor
        // 1 foot = 12 inches
        int inchesPerFoot = 12;

        // Create a variable totalInches to calculate total height in inches
        double totalInches = heightInCm / cmPerInch;

        // Create a variable feet to calculate height in feet (integer part)
        int feet = (int) totalInches / inchesPerFoot;

        // Create a variable inches to calculate remaining inches (decimal part)
        double inches = totalInches % inchesPerFoot;

        // Display the result
        System.out.println("Your Height in cm is " + heightInCm + " while in feet is " + feet + " and inches is " + inches);

        // Close the scanner
        input.close();
    }
}
