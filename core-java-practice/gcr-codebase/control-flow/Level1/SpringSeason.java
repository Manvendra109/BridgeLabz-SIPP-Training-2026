// Class to check if a given month and day falls in Spring Season
class SpringSeason {

    public static void main(String[] args) {

        // Check if command line arguments are provided
        if (args.length < 2) {

            // Display error message if arguments are not provided
            System.out.println("Please provide month and day as command line arguments");
            System.out.println("Usage: java SpringSeason <month> <day>");
            return;
        }

        // Create a variable month to store the month from command line argument
        int month = Integer.parseInt(args[0]);

        // Create a variable day to store the day from command line argument
        int day = Integer.parseInt(args[1]);

        // Create a boolean variable isSpringStart to check if date is March 20 or later
        boolean isSpringStart = (month == 3 && day >= 20) || (month > 3);

        // Create a boolean variable isSpringEnd to check if date is June 20 or earlier
        boolean isSpringEnd = (month == 6 && day <= 20) || (month < 6);

        // Create a boolean variable isSpringseason to check if date falls in Spring
        boolean isSpringseason = isSpringStart && isSpringEnd;

        // Check if the date falls in Spring Season (March 20 to June 20)
        if (isSpringseason) {

            // Display result if it is Spring Season
            System.out.println("Its a Spring Season");
        } else {

            // Display result if it is not Spring Season
            System.out.println("Not a Spring Season");
        }
    }
}
