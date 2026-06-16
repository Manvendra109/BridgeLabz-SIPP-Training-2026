// Class to check if a number is an Armstrong number
import java.util.Scanner;

class ArmstrongNumber {

    public static void main(String[] args) {

        // Create a Scanner Object to take user input from keyboard
        Scanner sc = new Scanner(System.in);

        // Prompt the user to enter a number
        System.out.print("Enter a number: ");

        // Create a variable number to store the number
        int number = sc.nextInt();

        // Create a variable originalNumber to store the original number
        int originalNumber = number;

        // Create a variable sum and initialize to 0
        int sum = 0;

        // Calculate the sum of cubes of digits
        while (originalNumber != 0) {

            // Extract the last digit using modulus operator
            int digit = originalNumber % 10;

            // Add the cube of the digit to sum
            sum += digit * digit * digit;

            // Remove the last digit by dividing by 10
            originalNumber /= 10;
        }

        // Check if sum equals the original number
        if (sum == number) {

            // Display if number is Armstrong number
            System.out.println("Armstrong Number");
        } else {

            // Display if number is not Armstrong number
            System.out.println("Not an Armstrong Number");
        }

        // Close the scanner
        sc.close();
    }
}
