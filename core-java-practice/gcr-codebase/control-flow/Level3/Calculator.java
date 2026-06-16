// Class to create a calculator using switch-case
import java.util.Scanner;

class Calculator {

    public static void main(String[] args) {

        // Create a Scanner Object to take user input from keyboard
        Scanner sc = new Scanner(System.in);

        // Prompt the user to enter the first number
        System.out.print("Enter first number: ");

        // Create a variable first to store the first number
        double first = sc.nextDouble();

        // Prompt the user to enter the operator
        System.out.print("Enter operator (+, -, *, /): ");

        // Create a variable op to store the operator
        String op = sc.next();

        // Prompt the user to enter the second number
        System.out.print("Enter second number: ");

        // Create a variable second to store the second number
        double second = sc.nextDouble();

        // Use switch-case to perform the operation based on the operator
        switch (op) {

            // Case for addition
            case "+":

                // Perform addition and display result
                System.out.println("Result = " + (first + second));
                break;

            // Case for subtraction
            case "-":

                // Perform subtraction and display result
                System.out.println("Result = " + (first - second));
                break;

            // Case for multiplication
            case "*":

                // Perform multiplication and display result
                System.out.println("Result = " + (first * second));
                break;

            // Case for division
            case "/":

                // Check if second number is not zero to avoid division by zero
                if (second != 0) {

                    // Perform division and display result
                    System.out.println("Result = " + (first / second));
                } else {

                    // Display error message for division by zero
                    System.out.println("Cannot divide by zero");
                }
                break;

            // Default case for invalid operator
            default:

                // Display error for invalid operator
                System.out.println("Invalid Operator");
        }

        // Close the scanner
        sc.close();
    }
}
