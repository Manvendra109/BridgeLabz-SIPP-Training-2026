// Class to check if a year is a leap year using multiple if-else conditions
import java.util.Scanner;

class LeapYearMultipleIfElse {

    public static void main(String[] args) {

        // Create a Scanner Object to take user input from keyboard
        Scanner sc = new Scanner(System.in);

        // Prompt the user to enter a year
        System.out.print("Enter a year: ");

        // Create a variable year to store the year value
        int year = sc.nextInt();

        // Check if the year is valid (1582 or later)
        if (year < 1582) {

            // Display error if year is before 1582
            System.out.println("Valid only for year 1582 or later");
        } 
        // Check if the year is divisible by 400 (leap year)
        else if (year % 400 == 0) {

            // Display result if divisible by 400
            System.out.println("Leap Year");
        } 
        // Check if the year is divisible by 100 (not a leap year)
        else if (year % 100 == 0) {

            // Display result if divisible by 100
            System.out.println("Not a Leap Year");
        } 
        // Check if the year is divisible by 4 (leap year)
        else if (year % 4 == 0) {

            // Display result if divisible by 4
            System.out.println("Leap Year");
        } 
        // Otherwise it is not a leap year
        else {

            // Display result for other cases
            System.out.println("Not a Leap Year");
        }

        // Close the scanner
        sc.close();
    }
}
