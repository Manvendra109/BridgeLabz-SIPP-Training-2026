// Class to demonstrate double operations and operator precedence
import java.util.Scanner;

class DoubleOperation {

    public static void main(String[] args) {

        // Create a Scanner Object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create a variable a to store the first double value
        double a;

        // Create a variable b to store the second double value
        double b;

        // Create a variable c to store the third double value
        double c;

        // Prompt the user to enter value for a
        System.out.print("Enter the value of a: ");

        // Take user input for a
        a = input.nextDouble();

        // Prompt the user to enter value for b
        System.out.print("Enter the value of b: ");

        // Take user input for b
        b = input.nextDouble();

        // Prompt the user to enter value for c
        System.out.print("Enter the value of c: ");

        // Take user input for c
        c = input.nextDouble();

        // Create a variable operation1 to compute a + b * c
        // Note: According to operator precedence, * is evaluated before +
        // So this evaluates as a + (b * c)
        double operation1 = a + b * c;

        // Create a variable operation2 to compute a * b + c
        // According to operator precedence, * is evaluated before +
        // So this evaluates as (a * b) + c
        double operation2 = a * b + c;

        // Create a variable operation3 to compute c + a / b
        // According to operator precedence, / is evaluated before +
        // So this evaluates as c + (a / b)
        double operation3 = c + a / b;

        // Create a variable operation4 to compute a % b + c
        // According to operator precedence, % is evaluated before +
        // So this evaluates as (a % b) + c
        double operation4 = a % b + c;

        // Display the results
        System.out.println("The results of Double Operations are:\n" +
                           "a + b * c = " + operation1 + "\n" +
                           "a * b + c = " + operation2 + "\n" +
                           "c + a / b = " + operation3 + "\n" +
                           "a % b + c = " + operation4);

        // Close the scanner
        input.close();
    }
}
