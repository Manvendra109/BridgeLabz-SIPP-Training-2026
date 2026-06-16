// Class to check whether a number is positive, negative, or zero
import java.util.Scanner;

class NumberSign {

    public static void main(String[] args) {

        // Create a Scanner Object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create a variable number to store the number
        int number;

        // Prompt the user to enter a number
        System.out.print("Enter a number: ");

        // Take user input for number
        number = input.nextInt();

        // Check if the number is positive
        if (number > 0) {

            // Display the result if number is positive
            System.out.println("The number " + number + " is positive.");
        } 
        // Check if the number is negative
        else if (number < 0) {

            // Display the result if number is negative
            System.out.println("The number " + number + " is negative.");
        } 
        // The number is zero
        else {

            // Display the result if number is zero
            System.out.println("The number " + number + " is zero.");
        }

        // Close the scanner
        input.close();
    }
}
