import java.util.Scanner;

public class StringCompareUsingCharAt {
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

        System.out.print("Enter first string: ");
        String first = scanner.next();
        System.out.print("Enter second string: ");
        String second = scanner.next();

        boolean usingCharAt = compareStrings(first, second);
        boolean usingBuiltIn = first.equals(second);

        System.out.println("Comparison using charAt(): " + usingCharAt);
        System.out.println("Comparison using equals(): " + usingBuiltIn);
        System.out.println("Both results are same: " + (usingCharAt == usingBuiltIn));

        scanner.close();
    }
}
