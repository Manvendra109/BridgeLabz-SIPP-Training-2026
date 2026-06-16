// Class to check if a number is a natural number and calculate sum
import java.util.Scanner;

class NaturalNumberSum {

    public static void main(String[] args) {

        // Create a Scanner Object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create a variable number to store the number
        int number;

        // Prompt the user to enter a number
        System.out.print("Enter a number: ");

        // Take user input for number
        number = input.nextInt();

        // Check if the number is a natural number (positive integer)
        if (number > 0) {

            // Create a variable sumUsingFormula to calculate sum using formula
            // Formula: n * (n+1) / 2
            int sumUsingFormula = (number * (number + 1)) / 2;

            // Display the result
            System.out.println("If the number is a positive integer then the output is\n" +
                               "The sum of " + number + " natural numbers is " + sumUsingFormula);
        } else {

            // Display the result if number is not natural
            System.out.println("The number " + number + " is not a natural number");
        }

        // Close the scanner
        input.close();
    }
}
