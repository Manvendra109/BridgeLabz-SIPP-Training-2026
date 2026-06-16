// Class to count down from user input value to 1 using for loop for rocket launch
import java.util.Scanner;

class CountdownFor {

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

        // Use the for loop to count down from counter to 1
        for (int i = counter; i >= 1; i--) {

            // Print the value of the counter
            System.out.println(i);
        }

        // Display launch message
        System.out.println("Blast Off!");

        // Close the scanner
        input.close();
    }
}
