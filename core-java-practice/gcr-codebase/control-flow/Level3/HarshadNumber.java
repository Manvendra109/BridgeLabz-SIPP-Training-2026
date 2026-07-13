// Class to check if a number is a Harshad number
import java.util.Scanner;

class HarshadNumber {

    public static void main(String[] args) {

        // Create a Scanner Object to take user input from keyboard
        Scanner sc = new Scanner(System.in);

        // Prompt the user to enter a number
        System.out.print("Enter a number: ");

        // Create a variable harshadNum to store the number
        int harshadNum = sc.nextInt();

        // Create a variable temp1 to store a copy of the number
        int temp1 = harshadNum;

        // Create a variable digitSum and initialize to 0
        int digitSum = 0;

        // Calculate the sum of digits
        while (temp1 != 0) {

            // Add the last digit to digitSum
            digitSum += temp1 % 10;

            // Remove the last digit by dividing by 10
            temp1 /= 10;
        }

        // Check if the number is divisible by the sum of its digits
        if (harshadNum % digitSum == 0) {

            // Display if number is Harshad number
            System.out.println("Harshad Number");
        } else {

            // Display if number is not Harshad number
            System.out.println("Not a Harshad Number");
        }

        // Close the scanner
        sc.close();
    }
}
