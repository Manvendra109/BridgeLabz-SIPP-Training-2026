import java.util.Scanner;

public class UniqueCharactersUsingCharAt {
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

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = scanner.nextLine();

        String[] unique = uniqueCharacters(text);
        System.out.print("Unique characters: ");
        for (int i = 0; i < unique.length; i++) {
            System.out.print(unique[i]);
            if (i < unique.length - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();

        scanner.close();
    }
}
