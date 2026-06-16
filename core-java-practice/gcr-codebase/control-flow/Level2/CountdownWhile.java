// Class to count down from user input value to 1 using while loop for rocket launch
import java.util.Scanner;

class CountdownWhile {

    public static void main(String[] args) {

        // Create a Scanner Object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create a variable counter to take user inputted value for the countdown
        int counter;

        // Prompt the user to enter the countdown value
        System.out.print("Enter the countdown value: ");

        // Take user input for countdown value
        counter = input.nextInt();

        // Display start message
        System.out.println("Rocket Launch Countdown:");

        // Use the while loop to check if the counter is greater than or equal to 1
        while (counter >= 1) {

            // Print the value of the counter
            System.out.println(counter);

            // Decrement the counter
            counter--;
        }

        // Display launch message
        System.out.println("Blast Off!");

        // Close the scanner
        input.close();
    }
}
