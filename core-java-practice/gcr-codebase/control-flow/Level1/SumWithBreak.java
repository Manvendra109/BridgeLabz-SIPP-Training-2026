// Class to find the sum until the user enters 0 or a negative number using while loop and break statement
import java.util.Scanner;

class SumWithBreak {

    public static void main(String[] args) {

        // Create a Scanner Object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create a variable total of type double initialize to 0.0
        double total = 0.0;

        // Create a variable userInput to store the double value the user enters
        double userInput;

        // Display instruction message
        System.out.println("Enter numbers to sum. Enter 0 or a negative number to finish:");

        // Use infinite while loop as in while (true)
        while (true) {

            // Prompt the user to enter a number
            System.out.print("Enter a number: ");

            // Take the user entry
            userInput = input.nextDouble();

            // Check if the user entered 0 or a negative number to break the loop using break
            if (userInput <= 0) {

                // Break out of the loop if user enters 0 or negative number
                break;
            }

            // Add the user entered value to the total
            total = total + userInput;
        }

        // Display the total sum
        System.out.println("The total sum of entered numbers is " + total);

        // Close the scanner
        input.close();
    }
}
