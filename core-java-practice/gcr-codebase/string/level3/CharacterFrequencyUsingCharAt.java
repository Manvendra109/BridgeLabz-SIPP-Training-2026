import java.util.Scanner;

public class CharacterFrequencyUsingCharAt {
    private static String[][] characterFrequencies(String text) {
        int[] frequency = new int[256];
        for (int i = 0; i < text.length(); i++) {
            frequency[text.charAt(i)]++;
        }

        int uniqueCount = 0;
        for (int i = 0; i < 256; i++) {
            if (frequency[i] > 0) {
                uniqueCount++;
            }
        }

        String[][] result = new String[uniqueCount][2];
        int resultIndex = 0;
        for (int i = 0; i < 256; i++) {
            if (frequency[i] > 0) {
                result[resultIndex][0] = String.valueOf((char) i);
                result[resultIndex][1] = String.valueOf(frequency[i]);
                resultIndex++;
            }
        }

        return result;
    }

    private static void displayTable(String[][] table) {
        System.out.printf("%-15s %-10s%n", "Character", "Frequency");
        for (String[] row : table) {
            System.out.printf("%-15s %-10d%n", row[0], Integer.parseInt(row[1]));
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = scanner.nextLine();

        String[][] table = characterFrequencies(text);
        displayTable(table);

        scanner.close();
    }
}
