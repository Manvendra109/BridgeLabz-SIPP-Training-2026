// Class to calculate average marks in PCM (Physics, Chemistry, Maths)
class AverageMarksCalculation {

    public static void main(String[] args) {

        // Create a variable name to indicate the student
        String name = "Sam";

        // Create a variable mathsMarks and assign marks for Maths
        int mathsMarks = 94;

        // Create a variable physicsMarks and assign marks for Physics
        int physicsMarks = 95;

        // Create a variable chemistryMarks and assign marks for Chemistry
        int chemistryMarks = 96;

        // Create a variable totalMarks to calculate the sum of all marks
        int totalMarks = mathsMarks + physicsMarks + chemistryMarks;

        // Create a variable numberOfSubjects to store the number of subjects
        int numberOfSubjects = 3;

        // Create a variable averageMarks to calculate the average
        double averageMarks = (double) totalMarks / numberOfSubjects;

        // Display the result
        System.out.println(name + "'s average mark in PCM is " + averageMarks);
    }
}
