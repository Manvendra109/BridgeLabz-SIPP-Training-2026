import java.util.Scanner;

public class TrimSpacesUsingCharAt {
    private static int[] trimBounds(String text) {
        int start = 0;
        int end = text.length();

        while (start < end && text.charAt(start) == ' ') {
            start++;
        }

        while (end > start && text.charAt(end - 1) == ' ') {
            end--;
        }

        return new int[] { start, end };
    }

    private static String substringUsingCharAt(String text, int start, int end) {
        StringBuilder result = new StringBuilder();
        for (int i = start; i < end; i++) {
            result.append(text.charAt(i));
        }
        return result.toString();
    }

    private static boolean compareStrings(String first, String second) {
        if (first.length() != second.length()) {
            return false;
        }

        for (int i = 0; i < first.length(); i++) {
            if (first.charAt(i) != second.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text with spaces: ");
        String text = scanner.nextLine();

        int[] bounds = trimBounds(text);
        String customTrimmed = substringUsingCharAt(text, bounds[0], bounds[1]);
        String builtInTrimmed = text.trim();

        System.out.println("Trimmed using charAt(): [" + customTrimmed + "]");
        System.out.println("Trimmed using trim(): [" + builtInTrimmed + "]");
        System.out.println("Both results are same: " + compareStrings(customTrimmed, builtInTrimmed));

        scanner.close();
    }
}
