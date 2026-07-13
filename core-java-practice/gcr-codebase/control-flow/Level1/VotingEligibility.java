// Class to check whether a person can vote based on age
import java.util.Scanner;

class VotingEligibility {

    public static void main(String[] args) {

        // Create a Scanner Object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create a variable age to store the age of the person
        int age;

        // Prompt the user to enter their age
        System.out.print("Enter your age: ");

        // Take user input for age
        age = input.nextInt();

        // Create a variable votingAge to store the voting eligibility age
        int votingAge = 18;

        // Check if the person is eligible to vote
        if (age >= votingAge) {

            // Display the result if person can vote
            System.out.println("The person's age is " + age + " and can vote.");
        } else {

            // Display the result if person cannot vote
            System.out.println("The person's age is " + age + " and cannot vote.");
        }

        // Close the scanner
        input.close();
    }
}
