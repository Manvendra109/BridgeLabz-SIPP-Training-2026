import java.io.*;

public class CustomerFeedbackAnalyzer {
    public static void main(String[] args) {
        String feedbackFile = "feedback.txt";
        int goodCount = 0;
        
        try {
            BufferedReader br = new BufferedReader(new FileReader(feedbackFile));
            String line;
            int count = 0;
            
            while ((line = br.readLine()) != null && count < 5) {
                if (line.toLowerCase().contains("good")) {
                    goodCount++;
                }
                count++;
            }
            
            br.close();
            System.out.println("Good Feedback Count = " + goodCount);
        } catch (FileNotFoundException e) {
            System.out.println("Feedback file not found!");
        } catch (IOException e) {
            System.out.println("Error reading feedback file!");
        }
    }
}
