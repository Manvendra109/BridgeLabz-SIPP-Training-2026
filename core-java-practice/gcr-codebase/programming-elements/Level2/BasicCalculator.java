// Class to create a basic calculator for arithmetic operations
import java.util.Scanner;

class BasicCalculator {

    public static void main(String[] args) {

        // Create a Scanner Object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create a variable number1 to store the first number
        double number1;

        // Create a variable number2 to store the second number
        double number2;

        // Prompt the user to enter the first number
        System.out.print("Enter the first number: ");

        // Take user input for first number
        number1 = input.nextDouble();

        // Prompt the user to enter the second number
        System.out.print("Enter the second number: ");

        // Take user input for second number
        number2 = input.nextDouble();

        // Create a variable addition to calculate the addition
        double addition = number1 + number2;

        // Create a variable subtraction to calculate the subtraction
        double subtraction = number1 - number2;

        // Create a variable multiplication to calculate the multiplication
        double multiplication = number1 * number2;

        // Create a variable division to calculate the division
        double division = number1 / number2;

        // Display the result
        System.out.println("The addition, subtraction, multiplication, and division value of " + number1 + " and " + number2 + 
                           " is " + addition + ", " + subtraction + ", " + multiplication + ", and " + division);

        // Close the scanner
        input.close();
    }
}
