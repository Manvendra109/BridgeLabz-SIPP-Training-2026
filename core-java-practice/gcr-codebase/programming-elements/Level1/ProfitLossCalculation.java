// Class to calculate profit and loss amount and percentage
class ProfitLossCalculation {

    public static void main(String[] args) {

        // Create a variable costPrice and assign the cost price
        double costPrice = 129;

        // Create a variable sellingPrice and assign the selling price
        double sellingPrice = 191;

        // Create a variable profit to calculate the profit amount
        double profit = sellingPrice - costPrice;

        // Create a variable profitPercentage to calculate the profit percentage
        double profitPercentage = (profit / costPrice) * 100;

        // Display the result using multiline print statement
        System.out.println("The Cost Price is INR " + costPrice + " and Selling Price is INR " + sellingPrice + "\n" +
                           "The Profit is INR " + profit + " and the Profit Percentage is " + profitPercentage);
    }
}
