import java.util.Scanner;

public class ShortestAndLongestStringInText {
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

    private static int[] findShortestAndLongestIndexes(String[][] wordLengthTable) {
        if (wordLengthTable.length == 0) {
            return new int[] { -1, -1 };
        }

        int shortestIndex = 0;
        int longestIndex = 0;

        for (int i = 1; i < wordLengthTable.length; i++) {
            int currentLength = Integer.parseInt(wordLengthTable[i][1]);
            int shortestLength = Integer.parseInt(wordLengthTable[shortestIndex][1]);
            int longestLength = Integer.parseInt(wordLengthTable[longestIndex][1]);

            if (currentLength < shortestLength) {
                shortestIndex = i;
            }
            if (currentLength > longestLength) {
                longestIndex = i;
            }
        }

        return new int[] { shortestIndex, longestIndex };
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = scanner.nextLine();

        String[] words = splitUsingCharAt(text);
        String[][] wordLengthTable = wordsWithLengths(words);
        int[] indexes = findShortestAndLongestIndexes(wordLengthTable);

        if (indexes[0] == -1) {
            System.out.println("No words found.");
        } else {
            System.out.println("Shortest word: " + wordLengthTable[indexes[0]][0]
                    + " (length " + Integer.parseInt(wordLengthTable[indexes[0]][1]) + ")");
            System.out.println("Longest word: " + wordLengthTable[indexes[1]][0]
                    + " (length " + Integer.parseInt(wordLengthTable[indexes[1]][1]) + ")");
        }

        scanner.close();
    }
}
