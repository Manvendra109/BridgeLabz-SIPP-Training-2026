import java.util.Scanner;

public class PalindromeCheckUsingThreeLogics {
    private static boolean isPalindromeIterative(String text) {
        int start = 0;
        int end = text.length() - 1;
        while (start < end) {
            if (text.charAt(start) != text.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }

    private static boolean isPalindromeRecursive(String text, int start, int end) {
        if (start >= end) {
            return true;
        }
        if (text.charAt(start) != text.charAt(end)) {
            return false;
        }
        return isPalindromeRecursive(text, start + 1, end - 1);
    }

    private static char[] reverseUsingCharAt(String text) {
        char[] reversed = new char[text.length()];
        int index = 0;
        for (int i = text.length() - 1; i >= 0; i--) {
            reversed[index++] = text.charAt(i);
        }
        return reversed;
    }

    private static boolean isPalindromeUsingArrays(String text) {
        char[] original = text.toCharArray();
        char[] reversed = reverseUsingCharAt(text);

        if (original.length != reversed.length) {
            return false;
        }

        for (int i = 0; i < original.length; i++) {
            if (original[i] != reversed[i]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = scanner.nextLine();

        System.out.println("Palindrome using iterative logic: " + isPalindromeIterative(text));
        System.out.println("Palindrome using recursive logic: " + isPalindromeRecursive(text, 0, text.length() - 1));
        System.out.println("Palindrome using arrays: " + isPalindromeUsingArrays(text));

        scanner.close();
    }
}
