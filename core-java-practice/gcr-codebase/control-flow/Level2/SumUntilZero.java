// Class to find the sum of numbers until the user enters 0
import java.util.Scanner;

class SumUntilZero {

    public static void main(String[] args) {

        // Create a Scanner Object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create a variable total of type double initialize to 0.0
        double total = 0.0;

        // Create a variable userInput to store the double value the user enters
        double userInput;

        // Display instruction message
        System.out.println("Enter numbers to sum. Enter 0 to finish:");

        // Use the while loop to check if the user entered is 0
        while (true) {

            // Prompt the user to enter a number
            System.out.print("Enter a number: ");

            // Take user input for number
            userInput = input.nextDouble();

            // Check if the user entered value is 0
            if (userInput == 0) {

                // Break out of the loop if user enters 0
                break;
            }

            // If the user entered value is not 0 then add to the total
            total = total + userInput;
        }

        // Display the total sum
        System.out.println("The total sum of entered numbers is " + total);

        // Close the scanner
        input.close();
    }
}
