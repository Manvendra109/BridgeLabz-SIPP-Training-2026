// Class to distribute pens equally among students
class PenDistribution {

    public static void main(String[] args) {

        // Create a variable totalPens and assign the total number of pens
        int totalPens = 14;

        // Create a variable numberOfStudents and assign the number of students
        int numberOfStudents = 3;

        // Create a variable pensPerStudent to calculate pens each student gets
        // Using division operator
        int pensPerStudent = totalPens / numberOfStudents;

        // Create a variable remainingPens to calculate the remaining pens
        // Using modulus operator
        int remainingPens = totalPens % numberOfStudents;

        // Display the result
        System.out.println("The Pen Per Student is " + pensPerStudent + " and the remaining pen not distributed is " + remainingPens);
    }
}
