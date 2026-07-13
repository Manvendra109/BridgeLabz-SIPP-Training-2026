// Class to check if a year is a leap year using a single if condition
import java.util.Scanner;

class LeapYearSingleIfCondition {

    public static void main(String[] args) {

        // Create a Scanner Object to take user input from keyboard
        Scanner sc = new Scanner(System.in);

        // Prompt the user to enter a year
        System.out.print("Enter a year: ");

        // Create a variable year to store the year value
        int year = sc.nextInt();

        // Check if the year is leap year using a single if condition
        // Leap year if: year >= 1582 AND ((divisible by 4 AND not divisible by 100) OR (divisible by 400))
        if (year >= 1582 &&
                ((year % 4 == 0 && year % 100 != 0) ||
                 (year % 400 == 0))) {

            // Display result if year is leap year
            System.out.println("Leap Year");
        } else {

            // Display result if year is not leap year
            System.out.println("Not a Leap Year");
        }

        // Close the scanner
        sc.close();
    }
}
