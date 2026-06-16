// Class to convert distance from kilometers to miles
class DistanceConversion {

    public static void main(String[] args) {

        // Create a variable distanceInKm and assign the distance in kilometers
        double distanceInKm = 10.8;

        // Create a variable conversionFactor and assign the conversion factor
        // 1 km = 1.6 miles
        double conversionFactor = 1.6;

        // Create a variable distanceInMiles to calculate the distance in miles
        double distanceInMiles = distanceInKm * conversionFactor;

        // Display the result
        System.out.println("The distance " + distanceInKm + " km in miles is " + distanceInMiles);
    }
}
