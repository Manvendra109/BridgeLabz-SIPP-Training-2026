// Class to calculate discounted fee with user input for fee and discount percentage
import java.util.Scanner;

class FeeDiscountWithUserInput {

    public static void main(String[] args) {

        // Create a Scanner Object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create a variable fee to store the course fee
        double fee;

        // Create a variable discountPercent to store the discount percentage
        double discountPercent;

        // Prompt the user to enter the course fee
        System.out.print("Enter the course fee: ");

        // Take user input for course fee
        fee = input.nextDouble();

        // Prompt the user to enter the discount percentage
        System.out.print("Enter the discount percentage: ");

        // Take user input for discount percentage
        discountPercent = input.nextDouble();

        // Create a variable discount to calculate the discount amount
        double discount = (fee * discountPercent) / 100;

        // Create a variable discountedFee to calculate the final fee after discount
        double discountedFee = fee - discount;

        // Display the result
        System.out.println("The discount amount is INR " + discount + " and final discounted fee is INR " + discountedFee);

        // Close the scanner
        input.close();
    }
}
