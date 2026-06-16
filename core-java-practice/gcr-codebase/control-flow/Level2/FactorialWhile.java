// Class to find the factorial of an integer entered by the user using while loop
import java.util.Scanner;

class FactorialWhile {

    public static void main(String[] args) {

        // Create a Scanner Object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create a variable number to store the integer input from user
        int number;

        // Prompt the user to enter a number
        System.out.print("Enter a positive integer to find factorial: ");

        // Take an integer input from the user and assign it to the variable
        number = input.nextInt();

        // Check the user has entered a positive integer
        if (number < 0) {

            // Display error if negative number is entered
            System.out.println("Factorial is not defined for negative numbers!");
        } else if (number == 0) {

            // Display result for 0 (factorial of 0 is 1)
            System.out.println("The factorial of " + number + " is 1");
        } else {

            // Create a variable factorial to store the factorial result
            long factorial = 1;

            // Create a variable counter to iterate through the numbers
            int counter = 1;

            // Using a while loop, compute the factorial
            while (counter <= number) {

                // Multiply the factorial by counter
                factorial = factorial * counter;

                // Increment the counter
                counter++;
            }

            // Print the factorial at the end
            System.out.println("The factorial of " + number + " is " + factorial);
        }

        // Close the scanner
        input.close();
    }
}
