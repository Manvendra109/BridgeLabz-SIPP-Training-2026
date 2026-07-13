// Class to calculate the area of a triangle in square inches and square centimeters
import java.util.Scanner;

class TriangleAreaCalculation {

    public static void main(String[] args) {

        // Create a Scanner Object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create a variable base to store the base of the triangle in cm
        double base;

        // Create a variable height to store the height of the triangle in cm
        double height;

        // Prompt the user to enter the base in cm
        System.out.print("Enter the base of the triangle in cm: ");

        // Take user input for base
        base = input.nextDouble();

        // Prompt the user to enter the height in cm
        System.out.print("Enter the height of the triangle in cm: ");

        // Take user input for height
        height = input.nextDouble();

        // Create a variable areaInSquareCm to calculate area in square centimeters
        // Formula: Area of Triangle = 1/2 * base * height
        double areaInSquareCm = (base * height) / 2;

        // Create a variable cmPerInch to store the conversion factor
        // 1 inch = 2.54 cm
        double cmPerInch = 2.54;

        // Create a variable conversionFactor to convert cm² to in²
        // 1 cm² = (1/2.54)² in²
        double conversionFactor = cmPerInch * cmPerInch;

        // Create a variable areaInSquareInch to calculate area in square inches
        double areaInSquareInch = areaInSquareCm / conversionFactor;

        // Display the result
        System.out.println("The Area of the triangle in sq in is " + areaInSquareInch + " and sq cm is " + areaInSquareCm);

        // Close the scanner
        input.close();
    }
}
