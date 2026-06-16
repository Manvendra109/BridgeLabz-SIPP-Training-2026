// Class to find the quotient and remainder of two numbers
import java.util.Scanner;

class QuotientRemainderCalculation {

    public static void main(String[] args) {

        // Create a Scanner Object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create a variable number1 to store the first number (dividend)
        int number1;

        // Create a variable number2 to store the second number (divisor)
        int number2;

        // Prompt the user to enter the first number
        System.out.print("Enter the first number (dividend): ");

        // Take user input for first number
        number1 = input.nextInt();

        // Prompt the user to enter the second number
        System.out.print("Enter the second number (divisor): ");

        // Take user input for second number
        number2 = input.nextInt();

        // Create a variable quotient to calculate the quotient using division operator (/)
        int quotient = number1 / number2;

        // Create a variable remainder to calculate the remainder using moduli operator (%)
        int remainder = number1 % number2;

        // Display the result
        System.out.println("The Quotient is " + quotient + " and Remainder is " + remainder + " of two number " + number1 + " and " + number2);

        // Close the scanner
        input.close();
    }
}
