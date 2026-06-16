// Class to check if a number is prime
import java.util.Scanner;

class PrimeNumber {

    public static void main(String[] args) {

        // Create a Scanner Object to take user input from keyboard
        Scanner sc = new Scanner(System.in);

        // Prompt the user to enter a number
        System.out.print("Enter a number: ");

        // Create a variable primeNum to store the number
        int primeNum = sc.nextInt();

        // Create a boolean variable isPrime and initialize to true
        boolean isPrime = true;

        // Check if the number is less than or equal to 1 (not prime)
        if (primeNum <= 1) {

            // Set isPrime to false for numbers <= 1
            isPrime = false;
        } else {

            // Check if the number is divisible by any number from 2 to primeNum-1
            for (int i = 2; i < primeNum; i++) {

                // If number is divisible by i, it is not prime
                if (primeNum % i == 0) {

                    // Set isPrime to false
                    isPrime = false;

                    // Break out of the loop
                    break;
                }
            }
        }

        // Display the result
        if (isPrime) {

            // Display if number is prime
            System.out.println("Prime Number");
        } else {

            // Display if number is not prime
            System.out.println("Not a Prime Number");
        }

        // Close the scanner
        sc.close();
    }
}
