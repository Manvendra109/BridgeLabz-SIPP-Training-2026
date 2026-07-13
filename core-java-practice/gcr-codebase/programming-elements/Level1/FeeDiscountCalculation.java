// Class to calculate the discounted fee for university course
class FeeDiscountCalculation {

    public static void main(String[] args) {

        // Create a variable fee and assign the course fee
        double fee = 125000;

        // Create a variable discountPercent and assign the discount percentage
        double discountPercent = 10;

        // Create a variable discount to calculate the discount amount
        double discount = (fee * discountPercent) / 100;

        // Create a variable discountedFee to calculate the final fee after discount
        double discountedFee = fee - discount;

        // Display the result
        System.out.println("The discount amount is INR " + discount + " and final discounted fee is INR " + discountedFee);
    }
}
