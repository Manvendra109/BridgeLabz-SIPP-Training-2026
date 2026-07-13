// Class to find the side of the square given the perimeter
import java.util.Scanner;

class SquareSideCalculation {

    public static void main(String[] args) {

        // Create a Scanner Object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create a variable perimeter to store the perimeter of the square
        double perimeter;

        // Prompt the user to enter the perimeter
        System.out.print("Enter the perimeter of the square: ");

        // Take user input for perimeter
        perimeter = input.nextDouble();

        // Create a variable sidesInSquare to store the number of sides in a square
        int sidesInSquare = 4;

        // Create a variable side to calculate the side of the square
        // Formula: Perimeter of Square = 4 * side, so side = perimeter / 4
        double side = perimeter / sidesInSquare;

        // Display the result
        System.out.println("The length of the side is " + side + " whose perimeter is " + perimeter);

        // Close the scanner
        input.close();
    }
}
