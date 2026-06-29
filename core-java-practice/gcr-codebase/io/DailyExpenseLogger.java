import java.io.*;
import java.util.Scanner;

public class DailyExpenseLogger {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String expenseFile = "expenses.txt";
        
        try {
            PrintWriter pw = new PrintWriter(new FileWriter(expenseFile, true)); // append mode
            
            System.out.println("Enter expense category and amount (format: Category - Amount):");
            System.out.println("Type 'done' to finish:");
            
            String input;
            while (!(input = sc.nextLine()).equalsIgnoreCase("done")) {
                pw.println(input);
            }
            
            pw.close();
            System.out.println("Expenses logged successfully!");
        } catch (IOException e) {
            System.out.println("Error logging expenses!");
        }
        sc.close();
    }
}
