import java.io.*;
import java.util.Scanner;

public class SchoolResultPortal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String resultsFile = "results.txt";
        String reportFile = "report_card.txt";
        
        try {
            // Read results and compute average
            BufferedReader br = new BufferedReader(new FileReader(resultsFile));
            PrintWriter pw = new PrintWriter(new FileWriter(reportFile, true)); // append mode
            
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    String name = parts[0].trim();
                    int mark1 = Integer.parseInt(parts[1].trim());
                    int mark2 = Integer.parseInt(parts[2].trim());
                    double avg = (mark1 + mark2) / 2.0;
                    
                    String report = String.format("%s - Average: %.2f", name, avg);
                    pw.println(report);
                }
            }
            
            br.close();
            pw.close();
            System.out.println("Report generated successfully!");
        } catch (FileNotFoundException e) {
            System.out.println("Results file not found!");
        } catch (IOException e) {
            System.out.println("Error processing file!");
        }
        sc.close();
    }
}
