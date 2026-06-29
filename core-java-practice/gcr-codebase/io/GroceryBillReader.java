import java.io.*;

public class GroceryBillReader {
    public static void main(String[] args) {
        String billFile = "bill.txt";
        int lineCount = 0;
        
        try {
            BufferedReader br = new BufferedReader(new FileReader(billFile));
            String line;
            
            System.out.println("=== Bill Contents ===");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
                lineCount++;
            }
            
            br.close();
            System.out.println("\nTotal lines in file: " + lineCount);
        } catch (FileNotFoundException e) {
            System.out.println("Bill file not found!");
        } catch (IOException e) {
            System.out.println("Error reading bill file!");
        }
    }
}
