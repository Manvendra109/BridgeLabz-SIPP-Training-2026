// Class to count the number of digits in a number
import java.util.Scanner;

class CountDigits {

    public static void main(String[] args) {

        // Create a Scanner Object to take user input from keyboard
        Scanner sc = new Scanner(System.in);

        // Prompt the user to enter a number
        System.out.print("Enter a number: ");

        // Create a variable digitNumber to store the number
        int digitNumber = sc.nextInt();

        // Create a variable count and initialize to 0
        int count = 0;

        // Create a variable temp to store a copy of the number
        int temp = digitNumber;

        // Check if the number is 0
        if (temp == 0) {

            // Set count to 1 for number 0
            count = 1;
        } else {

            // Use while loop to count the digits
            while (temp != 0) {

                // Divide the number by 10 to remove the last digit
                temp /= 10;

                // Increment the count
                count++;
            }
        }

        // Display the result
        System.out.println("Number of Digits = " + count);

        // Close the scanner
        sc.close();
    }
}
