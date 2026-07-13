// Class to check if a number is divisible by 5
import java.util.Scanner;

class DivisibilityByFive {

    public static void main(String[] args) {

        // Create a Scanner Object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create a variable number to store the number
        int number;

        // Prompt the user to enter a number
        System.out.print("Enter a number: ");

        // Take user input for number
        number = input.nextInt();

        // Create a variable remainder to check divisibility
        int remainder = number % 5;

        // Create a variable isDivisible to store the result
        boolean isDivisible = (remainder == 0);

        // Display the result
        System.out.println("Is the number " + number + " divisible by 5? " + isDivisible);

        // Close the scanner
        input.close();
    }
}
