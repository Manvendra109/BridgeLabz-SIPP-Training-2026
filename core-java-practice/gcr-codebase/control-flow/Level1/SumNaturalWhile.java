// Class to find the sum of n natural numbers using while loop and compare with formula
import java.util.Scanner;

class SumNaturalWhile {

    public static void main(String[] args) {

        // Create a Scanner Object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create a variable number to store the user input number
        int number;

        // Prompt the user to enter a number
        System.out.print("Enter a natural number: ");

        // Take the user input number
        number = input.nextInt();

        // Take the user input number and check whether it's a Natural number
        if (number > 0) {

            // Create a variable sumUsingFormula to compute using formula
            // Formula: n * (n+1) / 2
            int sumUsingFormula = (number * (number + 1)) / 2;

            // Create a variable sumUsingLoop to compute using while loop
            int sumUsingLoop = 0;

            // Create a variable counter to iterate through natural numbers
            int counter = 1;

            // Use while loop to calculate sum
            while (counter <= number) {

                // Add the counter to the sum
                sumUsingLoop = sumUsingLoop + counter;

                // Increment the counter
                counter++;
            }

            // Display the results from both methods
            System.out.println("The sum of " + number + " natural numbers using formula: " + sumUsingFormula);
            System.out.println("The sum of " + number + " natural numbers using while loop: " + sumUsingLoop);

            // Compare the two results
            if (sumUsingFormula == sumUsingLoop) {

                // Display if results match
                System.out.println("Both results are equal. Computation is correct!");
            } else {

                // Display if results do not match
                System.out.println("Results do not match. There is an error in computation!");
            }
        } else {

            // Display if input is not a natural number
            System.out.println("The number " + number + " is not a natural number");
        }

        // Close the scanner
        input.close();
    }
}
