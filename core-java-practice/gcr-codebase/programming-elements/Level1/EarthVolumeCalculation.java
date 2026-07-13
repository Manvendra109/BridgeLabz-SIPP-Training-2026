// Class to calculate the volume of Earth in cubic kilometers and cubic miles
class EarthVolumeCalculation {

    public static void main(String[] args) {

        // Create a variable radiusInKm and assign the radius of Earth in kilometers
        double radiusInKm = 6378;

        // Create a variable pi to store the value of pi
        double pi = Math.PI;

        // Create a variable volumeInCubicKm to calculate volume in cubic kilometers
        // Formula: Volume of Sphere = (4/3) * pi * r^3
        double volumeInCubicKm = (4.0 / 3.0) * pi * radiusInKm * radiusInKm * radiusInKm;

        // Create a variable conversionFactor to convert km to miles
        // 1 km = 0.621371 miles
        double conversionFactor = 0.621371;

        // Create a variable radiusInMiles to convert radius from km to miles
        double radiusInMiles = radiusInKm * conversionFactor;

        // Create a variable volumeInCubicMiles to calculate volume in cubic miles
        double volumeInCubicMiles = (4.0 / 3.0) * pi * radiusInMiles * radiusInMiles * radiusInMiles;

        // Display the result
        System.out.println("The volume of earth in cubic kilometers is " + volumeInCubicKm + " and cubic miles is " + volumeInCubicMiles);
    }
}
