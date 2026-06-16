// Class to check which of the three numbers is the largest
import java.util.Scanner;

class LargestOfThree {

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

        // Create a variable isFirstLargest to check if first is the largest
        boolean isFirstLargest = (number1 > number2) && (number1 > number3);

        // Create a variable isSecondLargest to check if second is the largest
        boolean isSecondLargest = (number2 > number1) && (number2 > number3);

        // Create a variable isThirdLargest to check if third is the largest
        boolean isThirdLargest = (number3 > number1) && (number3 > number2);

        // Display the results
        System.out.println("Is the first number the largest? " + isFirstLargest);
        System.out.println("Is the second number the largest? " + isSecondLargest);
        System.out.println("Is the third number the largest? " + isThirdLargest);

        // Close the scanner
        input.close();
    }
}
