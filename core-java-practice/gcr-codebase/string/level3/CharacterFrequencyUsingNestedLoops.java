import java.util.Scanner;

public class CharacterFrequencyUsingNestedLoops {
    private static String[][] frequencyUsingNestedLoops(String text) {
        char[] characters = text.toCharArray();
        int[] frequency = new int[characters.length];

        for (int i = 0; i < characters.length; i++) {
            if (characters[i] == '0') {
                continue;
            }

            frequency[i] = 1;
            for (int j = i + 1; j < characters.length; j++) {
                if (characters[i] == characters[j]) {
                    frequency[i]++;
                    characters[j] = '0';
                }
            }
        }

        int uniqueCount = 0;
        for (int i = 0; i < characters.length; i++) {
            if (characters[i] != '0') {
                uniqueCount++;
            }
        }

        String[][] result = new String[uniqueCount][2];
        int resultIndex = 0;
        for (int i = 0; i < characters.length; i++) {
            if (characters[i] != '0') {
                result[resultIndex][0] = String.valueOf(characters[i]);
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

        String[][] table = frequencyUsingNestedLoops(text);
        displayTable(table);

        scanner.close();
    }
}
