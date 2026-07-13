// Class to check if a number is an Abundant number
import java.util.Scanner;

class AbundantNumber {

    public static void main(String[] args) {

        // Create a Scanner Object to take user input from keyboard
        Scanner sc = new Scanner(System.in);

        // Prompt the user to enter a number
        System.out.print("Enter a number: ");

        // Create a variable abundantNum to store the number
        int abundantNum = sc.nextInt();

        // Create a variable divisorSum and initialize to 0
        int divisorSum = 0;

        // Find the sum of all proper divisors (divisors excluding the number itself)
        for (int i = 1; i < abundantNum; i++) {

            // Check if i is a divisor of abundantNum
            if (abundantNum % i == 0) {

                // Add the divisor to divisorSum
                divisorSum += i;
            }
        }

        // Check if the sum of divisors is greater than the number
        if (divisorSum > abundantNum) {

            // Display if number is Abundant number
            System.out.println("Abundant Number");
        } else {

            // Display if number is not Abundant number
            System.out.println("Not an Abundant Number");
        }

        // Close the scanner
        sc.close();
    }
}
