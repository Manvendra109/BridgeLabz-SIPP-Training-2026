// Class to calculate the age of Harry based on birth year
class AgeCalculation {

    public static void main(String[] args) {

        // Create a variable name to indicate the person
        String name = "Harry";

        // Create a variable birthYear and assign the birth year
        int birthYear = 2000;

        // Create a variable currentYear and assign the current year
        int currentYear = 2024;

        // Create a variable age to calculate the age
        int age = currentYear - birthYear;

        // Display the result
        System.out.println(name + "'s age in " + currentYear + " is " + age);
    }
}
