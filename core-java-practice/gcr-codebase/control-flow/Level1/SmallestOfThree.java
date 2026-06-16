// Class to check if the first number is the smallest of three numbers
import java.util.Scanner;

class SmallestOfThree {

    public static void main(String[] args) {

        // Create a Scanner Object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create a variable number1 to store the first number
        int number1;

        // Create a variable number2 to store the second number
        int number2;

        // Create a variable number3 to store the third number
        int number3;

        // Prompt the user to enter the first number
        System.out.print("Enter the first number: ");

        // Take user input for first number
        number1 = input.nextInt();

        // Prompt the user to enter the second number
        System.out.print("Enter the second number: ");

        // Take user input for second number
        number2 = input.nextInt();

        // Prompt the user to enter the third number
        System.out.print("Enter the third number: ");

        // Take user input for third number
        number3 = input.nextInt();

        // Create a variable isFirstSmallest to check if first is the smallest
        boolean isFirstSmallest = (number1 < number2) && (number1 < number3);

        // Display the result
        System.out.println("Is the first number the smallest? " + isFirstSmallest);

        // Close the scanner
        input.close();
    }
}
