import java.util.Scanner;

public class SplitWordsAndLengthsTable {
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

    private static String[] splitUsingCharAt(String text) {
        int textLength = lengthWithoutBuiltIn(text);
        String[] tempWords = new String[textLength == 0 ? 0 : textLength];
        int wordCount = 0;
        int start = -1;

        for (int i = 0; i <= textLength; i++) {
            if (i < textLength && text.charAt(i) != ' ') {
                if (start == -1) {
                    start = i;
                }
            } else {
                if (start != -1) {
                    StringBuilder word = new StringBuilder();
                    for (int j = start; j < i; j++) {
                        word.append(text.charAt(j));
                    }
                    tempWords[wordCount++] = word.toString();
                    start = -1;
                }
            }
        }

        String[] words = new String[wordCount];
        for (int i = 0; i < wordCount; i++) {
            words[i] = tempWords[i];
        }
        return words;
    }

    private static String[][] wordsWithLengths(String[] words) {
        String[][] result = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            result[i][0] = words[i];
            result[i][1] = String.valueOf(lengthWithoutBuiltIn(words[i]));
        }
        return result;
    }

    private static void displayTable(String[][] wordLengthTable) {
        System.out.printf("%-20s %-10s%n", "Word", "Length");
        for (String[] row : wordLengthTable) {
            System.out.printf("%-20s %-10d%n", row[0], Integer.parseInt(row[1]));
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = scanner.nextLine();

        String[] words = splitUsingCharAt(text);
        String[][] wordLengthTable = wordsWithLengths(words);
        displayTable(wordLengthTable);

        scanner.close();
    }
}
