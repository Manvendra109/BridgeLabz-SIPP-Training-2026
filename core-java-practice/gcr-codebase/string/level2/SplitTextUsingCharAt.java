import java.util.Scanner;

public class SplitTextUsingCharAt {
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
        int[] spaceIndexes = new int[textLength];
        int spaceCount = 0;
        int wordCount = 0;
        boolean inWord = false;

        for (int i = 0; i < textLength; i++) {
            char current = text.charAt(i);
            if (current == ' ') {
                spaceIndexes[spaceCount++] = i;
                inWord = false;
            } else if (!inWord) {
                wordCount++;
                inWord = true;
            }
        }

        String[] words = new String[wordCount];
        int wordIndex = 0;
        int start = 0;

        for (int i = 0; i <= spaceCount; i++) {
            int end = (i < spaceCount) ? spaceIndexes[i] : textLength;
            if (end > start) {
                StringBuilder word = new StringBuilder();
                for (int j = start; j < end; j++) {
                    if (text.charAt(j) != ' ') {
                        word.append(text.charAt(j));
                    }
                }
                if (word.length() > 0) {
                    words[wordIndex++] = word.toString();
                }
            }
            start = end + 1;
        }

        return words;
    }

    private static boolean compareStringArrays(String[] first, String[] second) {
        if (first.length != second.length) {
            return false;
        }

        for (int i = 0; i < first.length; i++) {
            if (!first[i].equals(second[i])) {
                return false;
            }
        }
        return true;
    }

    private static void printWords(String label, String[] words) {
        System.out.print(label + ": ");
        for (int i = 0; i < words.length; i++) {
            System.out.print(words[i]);
            if (i < words.length - 1) {
                System.out.print(" | ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = scanner.nextLine();

        String[] customSplit = splitUsingCharAt(text);
        String[] builtInSplit = text.split(" ");

        printWords("Words using charAt()", customSplit);
        printWords("Words using split()", builtInSplit);
        System.out.println("Both arrays are same: " + compareStringArrays(customSplit, builtInSplit));

        scanner.close();
    }
}
