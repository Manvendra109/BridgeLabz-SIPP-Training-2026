import java.util.Scanner;

public class CharacterFrequencyUsingUniqueCharacters {
    private static int lengthWithoutBuiltIn(String text) {
        int count = 0;
        while (true) {
            try {
                text.charAt(count);
                count++;
            } catch (StringIndexOutOfBoundsException exception) {
                break;
            }
        }
        return count;
    }

    private static String[] uniqueCharacters(String text) {
        int textLength = lengthWithoutBuiltIn(text);
        String[] result = new String[textLength];
        int resultIndex = 0;

        for (int i = 0; i < textLength; i++) {
            char current = text.charAt(i);
            boolean seenBefore = false;
            for (int j = 0; j < i; j++) {
                if (text.charAt(j) == current) {
                    seenBefore = true;
                    break;
                }
            }
            if (!seenBefore) {
                result[resultIndex++] = String.valueOf(current);
            }
        }

        String[] unique = new String[resultIndex];
        for (int i = 0; i < resultIndex; i++) {
            unique[i] = result[i];
        }
        return unique;
    }

    private static String[][] uniqueCharacterFrequencies(String text) {
        String[] unique = uniqueCharacters(text);
        String[][] result = new String[unique.length][2];

        for (int i = 0; i < unique.length; i++) {
            char target = unique[i].charAt(0);
            int count = 0;
            for (int j = 0; j < text.length(); j++) {
                if (text.charAt(j) == target) {
                    count++;
                }
            }
            result[i][0] = unique[i];
            result[i][1] = String.valueOf(count);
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

        String[][] table = uniqueCharacterFrequencies(text);
        displayTable(table);

        scanner.close();
    }
}
