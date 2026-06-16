// Class to calculate the total purchase price
import java.util.Scanner;

class TotalPriceCalculation {

    public static void main(String[] args) {

        // Create a Scanner Object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create a variable unitPrice to store the unit price of an item
        double unitPrice;

        // Create a variable quantity to store the quantity to be bought
        double quantity;

        // Prompt the user to enter the unit price
        System.out.print("Enter the unit price of the item in INR: ");

        // Take user input for unit price
        unitPrice = input.nextDouble();

        // Prompt the user to enter the quantity
        System.out.print("Enter the quantity to be bought: ");

        // Take user input for quantity
        quantity = input.nextDouble();

        // Create a variable totalPrice to calculate the total purchase price
        double totalPrice = unitPrice * quantity;

        // Display the result
        System.out.println("The total purchase price is INR " + totalPrice + " if the quantity " + quantity + " and unit price is INR " + unitPrice);

        // Close the scanner
        input.close();
    }
}
